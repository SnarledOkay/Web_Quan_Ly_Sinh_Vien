package service;

import dto.StudentClass.ClassSearchCriteriaDTO;
import dto.StudentClass.StudentClassCreateDTO;
import dto.StudentClass.StudentClassDTO;
import dto.StudentClass.StudentClassUpdateDTO;
import entities.Enums.Status;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface StudentClassService {
    StudentClassDTO createStudentClass(StudentClassCreateDTO createDTO);

    List<StudentClassDTO> getAllClasses();

    StudentClassDTO updateClassInfo(String classId, StudentClassUpdateDTO updateDTO);
    StudentClassDTO updateClassStatus(String classId, Status status);
    StudentClassDTO transferAllStudent(String classIdFrom, String classIdTo);
    StudentClassDTO transferMultipleStudent(List<String> studentList, String classIdTo);
    StudentClassDTO transferStudent(String studentId, String classIdTo);

    void deleteClass(String classId);
    void bulkDeleteClass(List<String> classList);


    List<StudentClassDTO> searchClassesByCriteria(ClassSearchCriteriaDTO criteria);

    List<StudentClassDTO> getClassesByMajor(String majorId);
    List<StudentClassDTO> getClassesByYear(String classYearId);
    List<StudentClassDTO> getClassesByProfessor(String professorId);
    List<StudentClassDTO> getClassesByStatus(Status status);
    List<StudentClassDTO> getClassesByMajorAndYear(String majorId, String classYearId);
    List<StudentClassDTO> getClassesByStudent(String studentId);

    StudentClassDTO addStudentToClass(String classId, String studentId);
    StudentClassDTO removeStudentFromClass(String classId, String studentId);
    StudentClassDTO addMultipleStudentsToClass(String classId, Set<String> studentIds);
    StudentClassDTO removeMultipleStudentsFromClass(String classId, Set<String> studentIds);

    StudentClassDTO assignProfessorToClass(String classId, String professorId);
    StudentClassDTO removeProfessorFromClass(String classId);

    Set<String> getStudentListFromClass(String classId);
    int getStudentCountInClass(String classId);
    List<StudentClassDTO> getClassesWithMinimumStudents(int minSize);
    List<StudentClassDTO> getClassesWithMaximumStudents(int maxSize);
    List<StudentClassDTO> getClassesWithoutProfessor();
    List<StudentClassDTO> getEmptyClasses();

    boolean isStudentInClass(String classId, String studentId);
    boolean classExists(String classYearId, String majorId);

    List<StudentClassDTO> getClassesByProfessorAndStatus(String professorId, Status status);

    StudentClassDTO replaceStudentList(String classId, Set<String> newStudentList);

    List<StudentClassDTO> getActiveClasses();
    List<StudentClassDTO> getInactiveClasses();
}
