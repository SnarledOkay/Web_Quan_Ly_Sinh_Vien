package service.impl;

import dto.Student.StudentCreateDTO;
import dto.Student.StudentDTO;
import dto.Student.StudentSearchCriteriaDTO;
import dto.User.UserUpdateDTO;
import entities.Enums.EnrollmentStatus;
import entities.Enums.Status;
import entities.Enums.StudentStatus;
import entities.People.Student;
import entities.University.Course;
import entities.University.Major;
import entities.University.StudentClass;
import entities.Verification.Enrollment;
import mapper.StudentMapper;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import repository.*;
import service.StudentService;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class StudentServiceImpl implements StudentService {
    private StudentRepository studentRepository ;
    private UserRepository userRepository ;
    private StudentClassRepository studentClassRepository;
    private CourseRepository courseRepository ;
    private StudentMapper studentMapper ;
    private MajorServiceImpl majorService ;
    private EnrollmentRepository enrollmentRepository;
    private MajorRepository majorRepository ;

    @Override
    public StudentDTO createStudent(StudentCreateDTO dto) {
        Student newStudent = new Student();
        if(userRepository.existsByUsername(dto.getUsername())){
            throw new IllegalStateException("Username is already used by another user");
        }
        newStudent.setUsername(dto.getUsername());
        newStudent.setPassword(dto.getPassword());
        newStudent.setFullName(dto.getFullName());
        newStudent.setGender(dto.getGender());
        newStudent.setDateOfBirth(dto.getDateOfBirth());
        newStudent.setRoles(dto.getRoles());

        newStudent.setMajorId(dto.getMajorId());
        newStudent.setClassYear(dto.getClassYear());

        String year = dto.getClassYear() ;
        long count = studentRepository.countByMajorIdAndClassYear(dto.getMajorId(),year);
        String sequence = String.format("%03d", count+1);
        String generatedId = year + dto.getMajorId() + sequence ;
        newStudent.setStudentId(generatedId);

        newStudent.setCreatedAt(LocalDateTime.now());
        newStudent.setUpdatedAt(LocalDateTime.now());
        newStudent.setStatus(StudentStatus.UNASSIGNED);

        Student savedStudent = studentRepository.save(newStudent);
        return studentMapper.convertToDTO(savedStudent);
    }

    @Override
    public List<StudentDTO> bulkCreateStudents(List<StudentCreateDTO> dtos) {
        List<Student> newStudents = new ArrayList<>() ;
        for(StudentCreateDTO createDTO:dtos){
            Student student = new Student() ;
            if(userRepository.existsByUsername(createDTO.getUsername())) continue;

            student.setUsername(createDTO.getUsername());
            student.setPassword(createDTO.getPassword());
            student.setFullName(createDTO.getFullName());
            student.setDateOfBirth(createDTO.getDateOfBirth());
            student.setGender(createDTO.getGender());
            student.setRoles(createDTO.getRoles());

            String year = createDTO.getClassYear();
            String majorId = createDTO.getMajorId();
            student.setClassYear(year);
            student.setMajorId(majorId);

            long count = studentRepository.countByMajorIdAndClassYear(majorId,year);
            String sequence = String.format("%03d",count+1);
            String generatedId = year + majorId + sequence ;

            student.setStudentId(generatedId);
            student.setCreatedAt(LocalDateTime.now());
            student.setUpdatedAt(LocalDateTime.now());
            student.setStatus(StudentStatus.UNASSIGNED);

            newStudents.add(student);
        }
        studentRepository.saveAll(newStudents);
        return newStudents.stream().map(studentMapper::convertToDTO).toList() ;
    }

    @Override
    @Transactional
    @PreAuthorize("#studentId == authentication.name or hasRole('ADMIN')")
    public StudentDTO updateStudent(String studentId, UserUpdateDTO updateInfo) {
        Optional<Student> student = studentRepository.findById(studentId);
        if(student.isEmpty()) throw new RuntimeException("Student cannot be found");
        Student updatedStudent = student.get();
        if(updateInfo.getUsername() != null){
            if(userRepository.existsByUsername(updateInfo.getUsername())){
                throw new IllegalStateException("Username is being used by another user");
            }
            updatedStudent.setUsername(updateInfo.getUsername());
        }
        if(updateInfo.getEmail() != null){
            if(userRepository.existsByEmail(updateInfo.getEmail())){
                throw new IllegalStateException("Email is being used by another user");
            }
            updatedStudent.setEmail(updateInfo.getEmail());
        }
        if(updateInfo.getPhoneNumber() != null){
            if(userRepository.existsByPhoneNumber(updateInfo.getPhoneNumber())){
                throw new IllegalStateException("Phone number is being used by another user");
            }
        }
        if(updateInfo.getFullName() != null){
            updatedStudent.setFullName(updateInfo.getFullName());
        }
        if(updateInfo.getGender() != null){
            updatedStudent.setGender(updateInfo.getGender());
        }
        if(updateInfo.getLocationOfBirth() != null){
            updatedStudent.setLocationOfBirth(updateInfo.getLocationOfBirth());
        }
        if(updateInfo.getDateOfBirth() != null){
            updatedStudent.setDateOfBirth(updateInfo.getDateOfBirth());
        }
        if(updateInfo.getRoles() != null){
            updatedStudent.setRoles(updateInfo.getRoles());
        }

        updatedStudent.setUpdatedAt(LocalDateTime.now());
        Student savedStudent = studentRepository.save(updatedStudent);
        return studentMapper.convertToDTO(savedStudent);
    }

    @Override
    public void deleteStudent(String studentId) {
        Optional<Student> student = studentRepository.findById(studentId);
        if(student.isEmpty()){
            throw new RuntimeException("Student cannot be found") ;
        }
        Student deletedStudent = student.get() ;
        removeStudentFromClasses(studentId);
        removeStudentFromCourses(studentId);
        studentRepository.delete(deletedStudent);
    }

    private void removeStudentFromCourses(String studentId){
        List<Course> joinedCourses = courseRepository.findByStudentIdsContaining(studentId);
        if(joinedCourses.isEmpty()){
            throw new IllegalStateException("Student is not joining any class");
        }
        for(Course course:joinedCourses){
            course.getStudentList().remove(studentId);
            courseRepository.save(course);
        }
    }

    private void removeStudentFromClasses(String studentId){
        List<StudentClass> joinedClasses = studentClassRepository.findByStudentIdsContaining(studentId);
        if(joinedClasses.isEmpty()){
            throw new IllegalStateException("Student is not joining any class");
        }
        for(StudentClass studentClass:joinedClasses){
            studentClass.getStudentList().remove(studentId);
            studentClassRepository.save(studentClass);
        }
    }

    @Override
    public void deleteStudentsByIds(List<String> studentIds) {
        for(String string:studentIds){
            Optional<Student> student = studentRepository.findById(string);
            if(student.isPresent()){
                Student deletedStudent = student.get() ;
                removeStudentFromCourses(string);
                removeStudentFromClasses(string);
                studentRepository.delete(deletedStudent);
            }
        }
    }

    @Override
    public StudentDTO getStudentById(String studentId) {
        Optional<Student> student = studentRepository.findById(studentId);
        if(student.isEmpty()){
            throw new RuntimeException("Student cannot be found");
        }
        Student selectedStudent = student.get();
        return studentMapper.convertToDTO(selectedStudent) ;
    }

    @Override
    public List<StudentDTO> getStudentsByIds(List<String> studentIds) {
        return studentRepository.findAllById(studentIds).stream().map(studentMapper::convertToDTO).toList() ;
    }

    @Override
    public List<StudentDTO> getAllStudents() {
        List<Student> students = studentRepository.findAll() ;
        return students.stream().map(studentMapper::convertToDTO).toList() ;
    }

    @Override
    public long getTotalStudentCount() {
        return studentRepository.count() ;
    }

    @Override
    public void updateStudentStatus(String studentId, StudentStatus status) {
        Optional<Student> student = studentRepository.findById(studentId);
        if(student.isEmpty()) throw new RuntimeException("Student cannot be found");
        Student updatedStudent = student.get();

        if(updatedStudent.getStatus().equals(StudentStatus.GRADUATED) || updatedStudent.getStatus().equals(StudentStatus.TERMINATED)){
            throw new IllegalStateException("Information of this student can no longer be modified");
        }
        if(status.equals(StudentStatus.GRADUATED)){
            if(!updatedStudent.getStatus().equals(StudentStatus.ONGOING)) throw new IllegalStateException("Student is not yet eligible for graduation");
            if(majorService.checkGraduationEligibility(studentId).isEligibleForGraduation()){
                updatedStudent.setStatus(StudentStatus.GRADUATED);
                Student savedStudent = studentRepository.save(updatedStudent);
                return;
            }
            throw new IllegalStateException("Student is not yet eligible for graduation");
        }
        else if(status.equals(StudentStatus.SUSPENDED) || status.equals(StudentStatus.POSTPONED) || status.equals(StudentStatus.TERMINATED)){
            List<StudentClass> joinedClasses = studentClassRepository.findByStudentIdsContaining(studentId);
            List<Course> joinedCourses = courseRepository.findByStudentIdsContaining(studentId);

            for(StudentClass classroom: joinedClasses){
                if(classroom.getStatus().equals(Status.ENDED) || classroom.getStatus().equals(Status.COMPLETED)) continue;
                classroom.getStudentList().remove(studentId);
            }
            studentClassRepository.saveAll(joinedClasses) ;

            for(Course course:joinedCourses){
                if(course.getStatus().equals(Status.COMPLETED) || course.getStatus().equals(Status.ENDED)) continue;
                Optional<Enrollment> enrollment = enrollmentRepository.findByStudentIdAndCourseId(studentId,course.getCourseId());
                if(enrollment.isEmpty()) continue;
                Enrollment updatedEnrollment = enrollment.get();
                if(updatedEnrollment.getStatus().equals(EnrollmentStatus.ONGOING)){
                    updatedEnrollment.setStatus(EnrollmentStatus.WITHDRAWN);
                }
                Enrollment savedEnrollment = enrollmentRepository.save(updatedEnrollment);
                course.getStudentList().remove(studentId);
            }
            courseRepository.saveAll(joinedCourses);
        }
        else updatedStudent.setStatus(status);
        Student savedStudent = studentRepository.save(updatedStudent);
    }

    @Override
    public void bulkUpdateStatus(Set<String> studentIds, StudentStatus status) {
        List<Student> students = studentRepository.findAllById(studentIds);

        Set<Student> modifiedStudents = new HashSet<>();
        Set<StudentClass> updatedClasses = new HashSet<>();
        Set<Course> updatedCourses = new HashSet<>();
        Set<Enrollment> modifiedEnrollments = new HashSet<>() ;

        for(Student updatedStudent:students){
            //Skip student that has graduated / stopped learning
            if(updatedStudent.getStatus().equals(StudentStatus.TERMINATED)
                    || updatedStudent.getStatus().equals(StudentStatus.GRADUATED)) continue;

            String studentId = updatedStudent.getStudentId();
//            Student has graduated
            if(status.equals(StudentStatus.GRADUATED)){
                if(!updatedStudent.getStatus().equals(StudentStatus.ONGOING)) continue;
                if(!majorService.checkGraduationEligibility(studentId).isEligibleForGraduation()) continue;

                updatedStudent.setStatus(StudentStatus.GRADUATED);
                modifiedStudents.add(updatedStudent);
            }

//            Student is soft deleted
            else if(status.equals(StudentStatus.SUSPENDED) ||
                    status.equals(StudentStatus.POSTPONED) ||
                    status.equals(StudentStatus.TERMINATED)){
                List<Enrollment> allEnrollments = enrollmentRepository.findByStudentId(studentId);
                Map<String,Enrollment> enrollmentMap = allEnrollments.stream().collect(Collectors.toMap(Enrollment::getCourseId,e -> e));

                //Delete student from their classes
                List<StudentClass> classes = studentClassRepository.findByStudentIdsContaining(studentId);
                for(StudentClass joinedClass:classes){
                    if(!joinedClass.getStatus().equals(Status.ACTIVE)) continue;
                    joinedClass.getStudentList().remove(studentId);
                    updatedClasses.add(joinedClass);
                }

                //Delete student from their courses
                List<Course> courses = courseRepository.findByStudentIdsContaining(studentId);
                for(Course joinedCourse:courses){
                    if(!joinedCourse.getStatus().equals(Status.ACTIVE)) continue;
                    if(joinedCourse.getStudentList().remove(studentId)){
                        updatedCourses.add(joinedCourse);
                    }
                    Enrollment updatedEnrollment = enrollmentMap.get(joinedCourse.getCourseId());

                    if(updatedEnrollment != null && updatedEnrollment.getStatus().equals(EnrollmentStatus.ONGOING)){
                        updatedEnrollment.setStatus(EnrollmentStatus.WITHDRAWN);
                        updatedEnrollment.setProfessorRemark("Admin Update: " + status);
                        modifiedEnrollments.add(updatedEnrollment);
                    }
                }

                updatedStudent.setStatus(status);
                modifiedStudents.add(updatedStudent);
            }
//            Student is assigned other statuses
            else{
                updatedStudent.setStatus(status);
                modifiedStudents.add(updatedStudent);
            }
        }

        studentRepository.saveAll(modifiedStudents);
        studentClassRepository.saveAll(updatedClasses);
        courseRepository.saveAll(updatedCourses);
        enrollmentRepository.saveAll(modifiedEnrollments);
    }

    @Override
    @Transactional
    public StudentDTO changeStudentMajor(String studentId, String majorId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student cannot be found"));
        Major major = majorRepository.findById(majorId)
                .orElseThrow(() -> new RuntimeException("Major cannot be found"));
        if(student.getMajorId().equals(majorId)) throw new IllegalStateException("Student is already studying this major");

        List<StudentClass> classes = studentClassRepository.findByStudentIdsContaining(studentId);
        for(StudentClass joinedClass:classes){
            if(joinedClass.getStatus().equals(Status.ACTIVE) && !joinedClass.getMajorId().equals(majorId)){
                joinedClass.getStudentList().remove(studentId);
                studentClassRepository.save(joinedClass);
            }
        }

        List<Course> joinedCourses = courseRepository.findByStudentIdsContaining(studentId);
        for(Course joinedCourse:joinedCourses){
            if(joinedCourse.getStatus().equals(Status.ACTIVE) && joinedCourse.getMajorId().equals(student.getMajorId())){
                Optional<Enrollment> enrollment = enrollmentRepository.findByStudentIdAndCourseId(studentId,joinedCourse.getCourseId());
                if(enrollment.isEmpty()) continue;
                Enrollment updatedEnrollment = enrollment.get() ;

                updatedEnrollment.setStatus(EnrollmentStatus.WITHDRAWN);
                updatedEnrollment.setProfessorRemark("System: Student's major changed");
                joinedCourse.getStudentList().remove(studentId) ;
                courseRepository.save(joinedCourse);
                enrollmentRepository.save(updatedEnrollment);
            }
        }

        student.setMajorId(majorId);
        student.setStatus(StudentStatus.UNASSIGNED);
        studentRepository.save(student);
        return studentMapper.convertToDTO(student);
    }

    @Override
    @Transactional
    public void bulkChangeMajor(Set<String> studentIds, String majorId) {
        List<Student> studentList = studentRepository.findAllById(studentIds);

        Set<Student> updatedStudents = new HashSet<>();
        Set<StudentClass> updatedClasses = new HashSet<>();
        Set<Course> updatedCourses = new HashSet<>();
        Set<Enrollment> updatedEnrollments = new HashSet<>();

        for(Student modifiedStudent:studentList){
            if(modifiedStudent.getMajorId().equals(majorId)) continue;

            String studentId = modifiedStudent.getStudentId();
            List<StudentClass> joinedClasses = studentClassRepository.findByStudentIdsContaining(studentId);
            List<Course> joinedCourses = courseRepository.findByStudentIdsContaining(studentId);

            for(StudentClass modifiedClass:joinedClasses){
                if(modifiedClass.getStatus().equals(Status.ACTIVE) && !modifiedClass.getMajorId().equals(majorId)){
                    modifiedClass.getStudentList().remove(studentId);
                    updatedClasses.add(modifiedClass);
                }
            }
            for(Course modifiedCourse:joinedCourses){
                if(modifiedCourse.getStatus().equals(Status.ACTIVE) && modifiedCourse.getMajorId().equals(modifiedStudent.getMajorId())){
                    modifiedCourse.getStudentList().remove(studentId);
                    Optional<Enrollment> enrollment = enrollmentRepository.findByStudentIdAndCourseId(studentId, modifiedCourse.getCourseId());

                    if(enrollment.isEmpty()) continue;
                    Enrollment modifiedEnrollment = enrollment.get() ;
                    modifiedEnrollment.setStatus(EnrollmentStatus.WITHDRAWN);
                    modifiedEnrollment.setProfessorRemark("System: Student's major changed");

                    updatedCourses.add(modifiedCourse);
                    updatedEnrollments.add(modifiedEnrollment);
                }
            }
            modifiedStudent.setStatus(StudentStatus.UNASSIGNED);
            modifiedStudent.setMajorId(majorId);
            updatedStudents.add(modifiedStudent);
        }
        studentRepository.saveAll(updatedStudents);
        studentClassRepository.saveAll(updatedClasses);
        courseRepository.saveAll(updatedCourses);
        enrollmentRepository.saveAll(updatedEnrollments);
    }

    @Override
    public void updateStudentScholarship(String studentId, int scholarship) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student cannot be found"));
        if(student.getScholarship() == null) student.setScholarship(Math.min(scholarship,100));
        else{
            int currentScholarship = student.getScholarship() ;
            if(scholarship < currentScholarship) System.out.println("Attention: New scholarship level is lower than new one");
            student.setScholarship(scholarship);
            Student savedStudent = studentRepository.save(student);
        }
    }

    @Override
    public void bulkUpdateScholarship(Set<String> studentIds, int scholarship) {
        for(String id:studentIds){
            Optional<Student> student = studentRepository.findById(id);
            if(student.isEmpty()) continue;
            Student updatedStudent = student.get();
            updatedStudent.setScholarship(scholarship);
            studentRepository.save(updatedStudent);
        }
    }

    @Override
    public List<StudentDTO> findStudentsByCriteria(StudentSearchCriteriaDTO dto) {
        return studentRepository.findBySearchCriteria(dto.getKeyword(),dto.getGender(),dto.getLocationOfBirth(), dto.getMajorId())
                .stream().map(studentMapper::convertToDTO).toList() ;
    }

    @Override
    public long getActiveStudentCount() {
        return studentRepository.countByStatusIn(List.of(StudentStatus.ONGOING)) ;
    }

    @Override
    public long getInactiveStudentCount() {
        return studentRepository.countByStatusIn(List.of(StudentStatus.POSTPONED,StudentStatus.SUSPENDED,StudentStatus.TERMINATED,StudentStatus.UNASSIGNED));
    }
}
