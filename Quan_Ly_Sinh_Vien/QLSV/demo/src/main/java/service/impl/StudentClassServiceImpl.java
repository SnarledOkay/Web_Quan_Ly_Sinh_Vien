package service.impl;

import dto.StudentClass.ClassSearchCriteriaDTO;
import dto.StudentClass.StudentClassCreateDTO;
import dto.StudentClass.StudentClassDTO;
import dto.StudentClass.StudentClassUpdateDTO;
import entities.Enums.Status;
import entities.Enums.StudentStatus;
import entities.People.Professor;
import entities.People.Student;
import entities.University.Major;
import entities.University.StudentClass;
import mapper.StudentClassMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import repository.MajorRepository;
import repository.ProfessorRepository;
import repository.StudentClassRepository;
import repository.StudentRepository;
import service.StudentClassService;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class StudentClassServiceImpl implements StudentClassService {
    private StudentClassRepository studentClassRepository ;
    private StudentClassMapper studentClassMapper ;
    private ProfessorRepository professorRepository ;
    private MajorRepository majorRepository ;
    private StudentRepository studentRepository ;

    @Override
    public StudentClassDTO createStudentClass(StudentClassCreateDTO createDTO) {
        StudentClass newClass = new StudentClass();
        newClass.setClassYearId(createDTO.getClassYearId());
        newClass.setMajorId(createDTO.getMajorId());
        newClass.setProfessorId(createDTO.getProfessorId());
        newClass.setStatus(createDTO.getStatus());

        StudentClass savedClass = studentClassRepository.save(newClass);
        return studentClassMapper.convertToDto(savedClass) ;
    }

    @Override
    public void deleteClass(String classId) {
        Optional<StudentClass> selectedClass = studentClassRepository.findById(classId);
        if(selectedClass.isEmpty()){
            throw new RuntimeException("Class cannot be found");
        }
        StudentClass deletedClass = selectedClass.get();
        if(deletedClass.getStudentList().isEmpty()){
            studentClassRepository.delete(deletedClass);
        }
        deletedClass.setStatus(Status.CANCELLED);
        StudentClass savedClass = studentClassRepository.save(deletedClass);
    }

    @Override
    @Transactional
    public void bulkDeleteClass(List<String> classList) {
        for (String classId:classList){
            StudentClass selectedClass = studentClassRepository.findById(classId)
                    .orElseThrow(() -> new RuntimeException("Class cannot be found"));
            if(!selectedClass.getStudentList().isEmpty()){
                throw new IllegalStateException("Cannot delete classes with students");
            }
            selectedClass.setStatus(Status.CANCELLED);
            studentClassRepository.save(selectedClass);
        }
    }

    @Override
    public StudentClassDTO updateClassInfo(String classId, StudentClassUpdateDTO updateDTO) {
        Optional<StudentClass> selectedClass = studentClassRepository.findById(classId);
        if(selectedClass.isEmpty()){
            throw new RuntimeException("Class cannot be found");
        }
        StudentClass updatedClass = selectedClass.get();
        if(updateDTO.getClassYearId() != null){
            updatedClass.setClassYearId(updateDTO.getClassYearId());
        }
        if(updateDTO.getStudentClassId() != null){
            updatedClass.setClassYearId(updateDTO.getStudentClassId());
        }
        if(updateDTO.getMajorId() != null){
            Optional<Major> selectedMajor = majorRepository.findById(updateDTO.getMajorId());
            if(selectedMajor.isEmpty()) throw new RuntimeException("Major cannot be found");
            Major major = selectedMajor.get() ;
            Professor professor = professorRepository.findById(updatedClass.getProfessorId()).get() ;
            if(!major.getMajorId().equals(professor.getMajorId())){
                System.out.println("Warning: Current professor does not have corresponding specialty");
            }
            updatedClass.setMajorId(updateDTO.getMajorId());
        }
        if(updateDTO.getProfessorId() != null){
            Optional<Professor> selectedProfessor = professorRepository.findById(updatedClass.getProfessorId());
            if(selectedProfessor.isEmpty()) throw new RuntimeException("Professor cannot be found");
            Professor professor = selectedProfessor.get() ;
            if(!professor.getMajorId().equals(updatedClass.getMajorId())){
                System.out.println("Warning: This professor does not have corresponding specialty");
            }
            updatedClass.setProfessorId(updatedClass.getProfessorId());
        }

        StudentClass savedClass = studentClassRepository.save(updatedClass);
        return studentClassMapper.convertToDto(savedClass);
    }

    @Override
    @Transactional
    public StudentClassDTO updateClassStatus(String classId, Status status) {
        Optional<StudentClass> selectedClass = studentClassRepository.findById(classId);
        if(selectedClass.isEmpty()) throw new RuntimeException("Class cannot be found");
        StudentClass updatedClass = selectedClass.get() ;

        if(status.equals(Status.CANCELLED)){
            if(!updatedClass.getStudentList().isEmpty()){
                throw new IllegalStateException("Cannot cancel class because there are students");
            }
        }
        updatedClass.setStatus(status);
        StudentClass savedClass = studentClassRepository.save(updatedClass);
        return studentClassMapper.convertToDto(savedClass);
    }

    @Override
    @Transactional
    public StudentClassDTO transferAllStudent(String classIdFrom, String classIdTo) {
        Optional<StudentClass> selectedClassFrom = studentClassRepository.findById(classIdFrom) ;
        Optional<StudentClass> selectedClassTo = studentClassRepository.findById(classIdTo);
        if(selectedClassTo.isEmpty() || selectedClassFrom.isEmpty()){
            throw new RuntimeException("One of two classes cannot be found");
        }
        StudentClass classFrom = selectedClassFrom.get();
        StudentClass classTo = selectedClassTo.get() ;
        if(classFrom.getStudentList().isEmpty()){
            throw new IllegalStateException("No student to be transferred from class " + classFrom.getClassId()) ;
        }
        for(String id:classFrom.getStudentList()){
            Optional<Student> selectedStudent = studentRepository.findById(id);
            if(selectedStudent.isEmpty()) throw new RuntimeException("Student cannot be found");
            classTo.getStudentList().add(id);
        }
        classFrom.setStudentList(null);
        StudentClass savedClassFrom = studentClassRepository.save(classFrom);
        StudentClass savedClassTo = studentClassRepository.save(classTo);
        return studentClassMapper.convertToDto(savedClassTo);
    }

    @Override
    @Transactional
    public StudentClassDTO transferStudent(String studentId, String classIdTo) {
        Student transferStudent = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student cannot be found"));
        StudentClass classTo = studentClassRepository.findById(classIdTo)
                .orElseThrow(() -> new RuntimeException("Class cannot be found"));
        if(classTo.getStudentList().contains(studentId)){
            throw new IllegalStateException("Student is already a member of this class");
        }
        if(!transferStudent.getMajorId().equals(classTo.getMajorId())){
            System.out.println("Warning: Student's major and class's major do not match");
        }
        classTo.getStudentList().add(studentId);
        StudentClass savedClass = studentClassRepository.save(classTo);
        return studentClassMapper.convertToDto(savedClass);
    }

    @Override
    @Transactional
    public StudentClassDTO transferMultipleStudent(List<String> studentList, String classIdTo) {
        Optional<StudentClass> selectedClassTo = studentClassRepository.findById(classIdTo) ;
        if(selectedClassTo.isEmpty()){
            throw new RuntimeException("One of two classes cannot be found");
        }
        StudentClass classTo = selectedClassTo.get() ;
        if(!classTo.getStatus().equals(Status.ACTIVE) && !classTo.getStatus().equals(Status.UPCOMING)){
            throw new IllegalStateException("Cannot transfer students to non-ongoing classes");
        }

        List<StudentClass> sourceClasses = studentClassRepository.findClassesContainingStudents(studentList,classIdTo);
        for(StudentClass sourceClass:sourceClasses){
            //removeAll is efficient
            boolean deleted = sourceClass.getStudentList().removeAll(studentList);
            if(deleted){
                studentClassRepository.save(sourceClass);
            }
        }
        classTo.getStudentList().addAll(studentList) ;
        StudentClass savedClassTo = studentClassRepository.save(classTo);
        System.out.println("Transferred students successfully");
        return studentClassMapper.convertToDto(savedClassTo);
    }

    @Override
    public StudentClassDTO addStudentToClass(String classId, String studentId) {
        StudentClass studentClass = studentClassRepository.findById(classId)
                .orElseThrow(()-> new RuntimeException("Class cannot be found"));
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student cannot be found"));
        if(!student.getMajorId().equals(studentClass.getMajorId())){
            System.out.println("Warning: Student's major and class's major don't match");
        }
        studentClass.getStudentList().add(studentId);
        StudentClass savedClass = studentClassRepository.save(studentClass);
        return studentClassMapper.convertToDto(savedClass);
    }

    @Override
    public StudentClassDTO addMultipleStudentsToClass(String classId, Set<String> studentIds) {
        StudentClass selectedClass = studentClassRepository.findById(classId)
                .orElseThrow(()-> new RuntimeException("Class cannot be found"));
        for(String id:studentIds){
            if(!selectedClass.getStudentList().contains(id)){
                Student selectedStudent = studentRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Student cannot be found"));
                if(!selectedStudent.getMajorId().equals(selectedClass.getMajorId())){
                    System.out.println("Warning: Student "+ selectedStudent.getFullName()+ "'s major doesn't match");
                }
                selectedClass.getStudentList().add(id);
            }
        }
        StudentClass savedClass = studentClassRepository.save(selectedClass);
        return studentClassMapper.convertToDto(savedClass);
    }

    @Override
    public List<StudentClassDTO> searchClassesByCriteria(ClassSearchCriteriaDTO criteria) {
        List<StudentClass> correspondingClasses = studentClassRepository.searchClassesByCriteria(criteria.getClassYearId(), criteria.getMajorId(),
                criteria.getProfessorId(),criteria.getStatus());
        return correspondingClasses.stream().map(studentClassMapper::convertToDto).toList();
    }

    @Override
    public List<StudentClassDTO> getAllClasses() {
        return studentClassRepository.findAll().stream().map(studentClassMapper::convertToDto).toList();
    }

    @Override
    public StudentClassDTO removeStudentFromClass(String classId, String studentId) {
        StudentClass selectedClass = studentClassRepository.findById(classId)
                .orElseThrow(() -> new RuntimeException("Class cannot be found"));
        Student selectedStudent = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student cannot be found"));
        if(!selectedClass.getStudentList().contains(selectedStudent.getStudentId())){
            throw new IllegalStateException("Student is not a member of this class");
        }
        selectedClass.getStudentList().remove(studentId);
        selectedStudent.setStatus(StudentStatus.UNASSIGNED);
        StudentClass savedClass = studentClassRepository.save(selectedClass);
        Student savedStudent = studentRepository.save(selectedStudent);
        return studentClassMapper.convertToDto(savedClass);
    }

    @Override
    public StudentClassDTO removeMultipleStudentsFromClass(String classId, Set<String> studentIds) {
        StudentClass selectedClass = studentClassRepository.findById(classId)
                .orElseThrow(() -> new RuntimeException("Class cannot be found"));
        for(String id:studentIds){
            Student selectedStudent = studentRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Student cannot be found"));
            if(selectedClass.getStudentList().contains(id)){
                selectedClass.getStudentList().remove(id);
                selectedStudent.setStatus(StudentStatus.UNASSIGNED);
                StudentClass savedClass = studentClassRepository.save(selectedClass);
                Student savedStudent = studentRepository.save(selectedStudent);
            }
            System.out.println("Student " + selectedStudent.getFullName() + " is not a member of this class");
        }
        return studentClassMapper.convertToDto(selectedClass);
    }

    @Override
    public int getStudentCountInClass(String classId) {
        StudentClass studentClass = studentClassRepository.findById(classId)
                .orElseThrow(() -> new RuntimeException("Class cannot be found"));
        return studentClass.getStudentList().size() ;
    }

    @Override
    @Transactional
    public StudentClassDTO assignProfessorToClass(String classId, String professorId) {
        StudentClass studentClass = studentClassRepository.findById(classId)
                .orElseThrow(() -> new RuntimeException("Class cannot be found"));
        Professor professor = professorRepository.findById(professorId)
                .orElseThrow(() -> new RuntimeException("Professor cannot be found"));
        int currentClassManaging = studentClassRepository.countByProfessorIdAndStatus(professorId,Status.ACTIVE);
        if(currentClassManaging >= 2){
            throw new IllegalStateException("This professor is already managing 2 classes");
        }
        if(!professor.getMajorId().equals(studentClass.getMajorId())){
            System.out.println("Warning: Professor's major and class's major don't match");
        }
        studentClass.setProfessorId(professorId);
        StudentClass savedClass = studentClassRepository.save(studentClass);
        return studentClassMapper.convertToDto(savedClass);
    }

    @Override
    public StudentClassDTO removeProfessorFromClass(String classId) {
        StudentClass studentClass = studentClassRepository.findById(classId)
                .orElseThrow(() -> new RuntimeException("Class cannot be found"));
        studentClass.setProfessorId(null);
        studentClass.setStatus(Status.SUSPENDED);
        StudentClass savedClass = studentClassRepository.save(studentClass);
        return studentClassMapper.convertToDto(savedClass);
    }
}
