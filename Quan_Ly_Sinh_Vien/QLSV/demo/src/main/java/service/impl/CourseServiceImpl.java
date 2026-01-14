package service.impl;

import dto.Course.CourseCreateDTO;
import dto.Course.CourseDTO;
import dto.Course.CourseSearchCriteriaDTO;
import dto.Course.CourseUpdateDTO;
import entities.Enums.Status;
import entities.Enums.EnrollmentStatus;
import entities.People.Professor;
import entities.People.Student;
import entities.University.Course;
import entities.University.Semester;
import entities.University.Subject;
import entities.Verification.Enrollment;
import mapper.CourseMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import repository.*;
import service.CourseService;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class CourseServiceImpl implements CourseService {
    private CourseRepository courseRepository ;
    private StudentRepository studentRepository ;
    private ProfessorRepository professorRepository ;
    private EnrollmentRepository enrollmentRepository;
    private CourseMapper courseMapper ;
    private SubjectRepository subjectRepository ;
    private SemesterRepository semesterRepository ;

    @Override
    public CourseDTO createCourse(CourseCreateDTO createDTO) {
        Course newCourse = new Course();
        if(courseRepository.existsByCourseId(createDTO.getCourseId())){
            throw new IllegalStateException("Course's ID overlaps with another");
        }
        newCourse.setCourseId(createDTO.getCourseId());
        if(courseRepository.existsByCourseName(createDTO.getCourseName())){
            System.out.println("Warning: Course's name overlaps with another");
        }
        newCourse.setCourseName(createDTO.getCourseName());
        newCourse.setMajorId(createDTO.getMajorId());

        Optional<Subject> subject = subjectRepository.findById(createDTO.getSubjectId());
        if(subject.isEmpty()) throw new RuntimeException("Subject cannot be found");
        newCourse.setSubjectId(createDTO.getSubjectId());

        Optional<Semester> semester = semesterRepository.findById(createDTO.getSemesterId());
        if(semester.isEmpty()) throw new RuntimeException("Semester cannot be found");
        newCourse.setSemesterId(createDTO.getSemesterId());

        newCourse.setWeekday(createDTO.getWeekday());
        newCourse.setStartTime(createDTO.getStartTime());
        newCourse.setDurationMinute(createDTO.getDurationMinute());
        newCourse.setStartDate(createDTO.getStartDate());
        newCourse.setEndDate(createDTO.getEndDate());

        newCourse.setLessonNumber(createDTO.getNumberOfLesson());
        newCourse.setCredit(createDTO.getCredits());
        newCourse.setAdmissionFee(createDTO.getAdmissionFee());

        newCourse.setStatus(Status.UPCOMING);
        Course savedCourse = courseRepository.save(newCourse);
        return courseMapper.convertToDTO(savedCourse);
    }

    @Override
    public void deleteCourse(String courseId) {
        Course deletedCourse = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course cannot be found"));
        if(deletedCourse.getStatus().equals(Status.COMPLETED) || deletedCourse.getStatus().equals(Status.ENDED)){
            throw new IllegalStateException("This course's information can no longer be edited");
        }
        if(deletedCourse.getStatus().equals(Status.CANCELLED)) return;
        if(!deletedCourse.getStudentList().isEmpty()){
            List<Enrollment> enrollments = enrollmentRepository.findByCourseId(courseId);
            for(Enrollment studentEnrollment:enrollments){
                studentEnrollment.setStatus(EnrollmentStatus.R_CANCELLED);
            }
            enrollmentRepository.saveAll(enrollments);
        }
//        deletedCourse.setStudentList(null);
        deletedCourse.setStatus(Status.CANCELLED);
        courseRepository.save(deletedCourse);
    }

    @Override
    public void deleteMultipleCourse(Set<String> courseList) {
        for(String courseId:courseList){
            Course course = courseRepository.findById(courseId)
                    .orElseThrow(() -> new RuntimeException("Course cannot be found"));
            if(course.getStatus().equals(Status.COMPLETED) || course.getStatus().equals(Status.ENDED)){
                System.out.println("Course's " + course.getCourseName() + " information can no longer be edited");
                continue;
            }
            if(course.getStatus().equals(Status.CANCELLED)) continue;
            if(!course.getStudentList().isEmpty()){
                List<Enrollment> enrollments = enrollmentRepository.findByCourseId(courseId);
                for(Enrollment studentEnrollment:enrollments){
                    studentEnrollment.setStatus(EnrollmentStatus.R_CANCELLED);
                    enrollmentRepository.save(studentEnrollment);
                }
            }
            course.setStatus(Status.CANCELLED);
            courseRepository.save(course);
        }
    }

    @Override
    public List<CourseDTO> getAllCourses() {
        return courseRepository.findAll().stream().map(courseMapper::convertToDTO).toList();
    }

    @Override
    public Optional<CourseDTO> getCourseById(String courseId) {
        return courseRepository.findById(courseId).map(courseMapper::convertToDTO);
    }

    @Override
    public CourseDTO updateCourseStatus(String courseID, Status newStatus) {
        Course course = courseRepository.findById(courseID)
                .orElseThrow(() -> new RuntimeException("Course cannot be found"));
        course.setStatus(newStatus);
        Course savedCourse = courseRepository.save(course);
        return courseMapper.convertToDTO(savedCourse);
    }

    @Override
    @Transactional
    public CourseDTO updateCourse(String courseId, CourseUpdateDTO dto) {
        Course updatedCourse = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course cannot be found"));
        if(dto.getCourseId() != null){
            if(dto.getCourseId().equals(updatedCourse.getCourseId())){
                throw new IllegalStateException("New course's ID must be different from old one");
            }
            if(courseRepository.existsByCourseId(dto.getCourseId())){
                throw new IllegalStateException("Course's ID overlaps with another");
            }
            updatedCourse.setCourseId(dto.getCourseId());
        }

        if(dto.getCourseName() != null){
            if(courseRepository.existsByCourseName(dto.getCourseName()) && !dto.getCourseName().equals(updatedCourse.getCourseName())){
                System.out.println("Warning: Course's name overlaps with another");
            }
            updatedCourse.setCourseName(dto.getCourseName());
        }

        if(dto.getSubjectId() != null){
            Optional<Subject> subject = subjectRepository.findById(dto.getSubjectId());
            if(subject.isEmpty()) throw new RuntimeException("Subject cannot be found");
            updatedCourse.setSubjectId(dto.getSubjectId());
        }

        if(dto.getSemesterId() != null){
            Optional<Semester> semester = semesterRepository.findById(dto.getSemesterId());
            if(semester.isEmpty()) throw new RuntimeException("Semester cannot be found");
            updatedCourse.setSemesterId(dto.getSemesterId());
        }

        if(dto.getWeekday() != null){
            updatedCourse.setWeekday(dto.getWeekday());
        }

        if(dto.getStartTime() != null){
            updatedCourse.setStartTime(dto.getStartTime());
        }

        if(dto.getStartDate() != null){
            if(dto.getStartDate().isAfter(updatedCourse.getStartDate())){
                throw new IllegalStateException("Start date must be before end date");
            }
            if(LocalDate.now().isBefore(dto.getStartDate())) updatedCourse.setStatus(Status.UPCOMING);
            if(LocalDate.now().isAfter(dto.getStartDate())) updatedCourse.setStatus(Status.ACTIVE);
            updatedCourse.setStartDate(dto.getStartDate());
        }

        if(dto.getEndDate() != null){
            if(dto.getEndDate().isBefore(updatedCourse.getStartDate())){
                throw new IllegalStateException("End date must be after start date");
            }
            if(LocalDate.now().isAfter(dto.getEndDate())) updatedCourse.setStatus(Status.ENDED);
            updatedCourse.setEndDate(dto.getEndDate());
        }

        if(dto.getNumberOfLessons() != 0){
            updatedCourse.setLessonNumber(dto.getNumberOfLessons());
        }

        if(dto.getCredits() != 0){
            updatedCourse.setCredit(dto.getCredits());
        }

        if(dto.getAdmissionFee() != 0){
            updatedCourse.setAdmissionFee(dto.getAdmissionFee());
        }

        if(dto.getMaxCapacity() != 0){
            int currentStudent = updatedCourse.getStudentList().size();
            if(currentStudent > dto.getMaxCapacity()) System.out.println("Current student list exceeds new capacity");
            updatedCourse.setCapacity(dto.getMaxCapacity());
        }

        Course savedCourse = courseRepository.save(updatedCourse);
        return courseMapper.convertToDTO(savedCourse);
    }

    @Override
    @Transactional
    public CourseDTO enrollStudent(String courseId, String studentId) {
        Course selectedCourse = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course cannot be found"));
        if(!selectedCourse.getStatus().equals(Status.ACTIVE) && !selectedCourse.getStatus().equals(Status.UPCOMING)){
            throw new IllegalStateException("Course is not available to enroll in");
        }
        if(getAvailableSlots(courseId) <= 0){
            System.out.println("Warning: Student is being added to a full course");
        }
        if(courseRepository.isStudentEnrolled(courseId,studentId)){
            throw new IllegalStateException("Student has already enrolled in this course");
        }
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student cannot be found"));

        List<Course> overlappingCourse = courseRepository.findStudentScheduleConflicts(studentId,courseId,
                selectedCourse.getWeekday(),selectedCourse.getStartTime(),selectedCourse.getEndTime());
        if(!overlappingCourse.isEmpty()){
            throw new IllegalStateException("Course overlaps with another course student has enrolled in");
        }
        selectedCourse.getStudentList().add(studentId);
        Enrollment newEnrollment = new Enrollment(studentId,courseId, EnrollmentStatus.ONGOING);
        Enrollment savedEnrollment = enrollmentRepository.save(newEnrollment);
        Course savedCourse = courseRepository.save(selectedCourse);
        return courseMapper.convertToDTO(savedCourse);
    }

    @Override
    @Transactional
    public CourseDTO enrollMultipleStudents(String courseId, Set<String> studentIds) {
        Course selectedCourse = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course cannot be found"));
        if(!selectedCourse.getStatus().equals(Status.ACTIVE) && !selectedCourse.getStatus().equals(Status.UPCOMING)){
            throw new IllegalStateException("This course is not available to enroll in");
        }
        if(getAvailableSlots(courseId) <= studentIds.size()){
            System.out.println("Warning: Students are being added to a full course");
        }
        for(String id:studentIds){
            Student student = studentRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Student cannot be found"));
            if(courseRepository.isStudentEnrolled(courseId,id)){
                System.out.println("Student " + student.getFullName() + " has already enrolled in this course");
                continue;
            }
            List<Course> overlappingCourses = courseRepository.findStudentScheduleConflicts(id,courseId,
                    selectedCourse.getWeekday(),selectedCourse.getStartTime(),selectedCourse.getEndTime());
            if(!overlappingCourses.isEmpty()){
                System.out.println("Student " + student.getFullName() + " has overlapping schedule");
                continue;
            }
            Enrollment newEnrollment = new Enrollment(id,courseId, EnrollmentStatus.ONGOING);
            selectedCourse.getStudentList().add(id);
            Enrollment savedEnrollment = enrollmentRepository.save(newEnrollment);
            Course savedCourse = courseRepository.save(selectedCourse);
        }
        return courseMapper.convertToDTO(selectedCourse);
    }

    // for when students postpone continuing the course
    @Override
    public CourseDTO unenrollStudent(String courseId, String studentId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course cannot be found"));
        Student selectedStudent = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student cannot be found"));
        if(!courseRepository.isStudentEnrolled(courseId,studentId)){
            throw new IllegalStateException("Student is not enrolled in this course");
        }
        Optional<Enrollment> enrollment = enrollmentRepository.findByStudentIdAndCourseId(studentId,courseId);
        if(enrollment.isEmpty()) throw new RuntimeException("Student's enrollment in this course cannot be found");
        course.getStudentList().remove(studentId);
        Enrollment studentEnrollment = enrollment.get();
        studentEnrollment.setStatus(EnrollmentStatus.POSTPONED);

        Course savedcourse = courseRepository.save(course);
        Enrollment savedEnrollment = enrollmentRepository.save(studentEnrollment);
        return courseMapper.convertToDTO(savedcourse);
    }

    @Override
    public CourseDTO unenrollMultipleStudents(String courseId, Set<String> studentIds) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course cannot be found"));
        for(String id:studentIds){
            Student selectedStudent = studentRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Student cannot be found"));
            if(!courseRepository.isStudentEnrolled(courseId,id)){
                System.out.println("Student " + selectedStudent.getFullName() + " is not enrolled in this course");
                continue;
            }
            Optional<Enrollment> enrollment = enrollmentRepository.findByStudentIdAndCourseId(id,courseId);
            if(enrollment.isEmpty()) throw new RuntimeException("Student's enrollment in this course cannot be found");
            Enrollment studentEnrollment = enrollment.get();
            course.getStudentList().remove(id);
            studentEnrollment.setStatus(EnrollmentStatus.POSTPONED);

            Enrollment savedEnrollment = enrollmentRepository.save(studentEnrollment);
        }
        Course savedCourse = courseRepository.save(course);
        return courseMapper.convertToDTO(course);
    }

    @Override
    public CourseDTO assignProfessor(String courseId, String professorId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course cannot be found"));
        Professor professor = professorRepository.findById(professorId)
                .orElseThrow(() -> new RuntimeException("Professor cannot be found"));
        if(!course.getProfessorId().isEmpty()){
            if(course.getProfessorId().equals(professorId)){
                throw new IllegalStateException("This professor is already managing this course");
            } else{
                throw new IllegalStateException("This course is already managed by another professor");
            }
        }
        if(courseRepository.existsProfessorScheduleConflict(professorId,courseId,course.getWeekday(),course.getStartDate(),
                course.getEndDate(),course.getStartTime(),course.getEndTime())){
            throw new IllegalStateException("This course overlaps with another course that this professor is managing");
        }
        course.setProfessorId(professorId);
        Course savedCourse = courseRepository.save(course);
        return courseMapper.convertToDTO(savedCourse);
    }

    @Override
    public CourseDTO removeProfessor(String courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course cannot be found"));
        course.setProfessorId(null);
        course.setStatus(Status.SUSPENDED);
        //No need for enrollment-type class for professor because there's no special info
        course.setEndDate(null);

        Course savedCourse = courseRepository.save(course);
        return courseMapper.convertToDTO(savedCourse);
    }

    @Override
    @Transactional
    public CourseDTO transferStudent(String fromCourseId, String toCourseId, String studentId) {
        Course selectedCourseFrom = courseRepository.findById(fromCourseId)
                .orElseThrow(() -> new RuntimeException("Course cannot be found"));
        Course selectedCourseTo = courseRepository.findById(toCourseId)
                .orElseThrow(() -> new RuntimeException("Course cannot be found"));
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student cannot be found"));
        if(!courseRepository.isStudentEnrolled(fromCourseId,studentId)){
            throw new IllegalStateException("Student is not enrolled in this course");
        }
        if(!selectedCourseTo.getStatus().equals(Status.UPCOMING) && !selectedCourseTo.getStatus().equals(Status.ACTIVE)){
            throw new IllegalStateException("Course is unavailable to enroll in");
        }
        if(getAvailableSlots(toCourseId) <= 0){
            System.out.println("Warning: Student is being added to a full course");
        }
        if(courseRepository.existsStudentScheduleConflict(studentId,toCourseId,selectedCourseTo.getWeekday(),selectedCourseTo.getStartDate(),
                selectedCourseTo.getEndDate(), selectedCourseTo.getStartTime(), selectedCourseTo.getEndTime())){
            throw new IllegalStateException("New course overlaps with another course that student is enrolled in");
        }

        Optional<Enrollment> enrollment = enrollmentRepository.findByStudentIdAndCourseId(studentId,fromCourseId);
        if(enrollment.isEmpty()) throw new RuntimeException("Student's enrollment cannot be found");
        Enrollment studentEnrollment = enrollment.get();

        selectedCourseFrom.getStudentList().remove(studentId);
        studentEnrollment.setStatus(EnrollmentStatus.TRANSFERRED);
        selectedCourseTo.getStudentList().add(studentId);

        Enrollment newEnrollment = new Enrollment(studentId,toCourseId, EnrollmentStatus.ONGOING);
        Enrollment savedNewEnrollment = enrollmentRepository.save(newEnrollment);
        return courseMapper.convertToDTO(selectedCourseTo);
    }

    //used for better efficiency
    @Override
    public int getAvailableSlots(String courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course cannot be found"));
        int currentEnrollment = courseRepository.countStudentsInCourse(courseId);
        return Math.max(course.getCapacity() - currentEnrollment,0) ;
    }

    @Override
    public List<CourseDTO> searchCourses(CourseSearchCriteriaDTO criteria) {
        List<Course> correspondingCourses = courseRepository.findBySearchCriteria(criteria.getKeyword(), criteria.getMajorId(), criteria.getSubjectId(),
                criteria.getSemesterId(), criteria.getProfessorId(), criteria.getWeekday(), criteria.getFromTime(), criteria.getFromDate(),
                criteria.getEndDate(), criteria.getHasAvailableSlots());
        return correspondingCourses.stream().map(courseMapper::convertToDTO).toList();
    }

    @Override
    public Integer getTotalCreditsForStudent(String studentId) {
        return courseRepository.getTotalCreditsForStudent(studentId);
    }

    @Override
    public Integer getTotalFeesForStudent(String studentId) {
        return courseRepository.getTotalFeesForStudent(studentId);
    }
}
