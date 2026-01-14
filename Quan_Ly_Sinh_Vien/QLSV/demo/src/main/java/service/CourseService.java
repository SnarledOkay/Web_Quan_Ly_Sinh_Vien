package service;

import dto.Course.CourseCreateDTO;
import dto.Course.CourseDTO;
import dto.Course.CourseSearchCriteriaDTO;
import dto.Course.CourseUpdateDTO;
import entities.Enums.Status;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface CourseService {
    CourseDTO createCourse(CourseCreateDTO createDTO);
    Optional<CourseDTO> getCourseById(String courseId);
    List<CourseDTO> getAllCourses();

    CourseDTO updateCourse(String courseId, CourseUpdateDTO dto);
    CourseDTO updateCourseStatus(String courseID, Status newStatus) ;
    void deleteCourse(String courseId);
    void deleteMultipleCourse(Set<String> courseList);

    List<CourseDTO> searchCourses(CourseSearchCriteriaDTO criteria);

    CourseDTO enrollStudent(String courseId, String studentId);

    CourseDTO unenrollStudent(String courseId, String studentId);

    CourseDTO enrollMultipleStudents(String courseId, Set<String> studentIds);

    CourseDTO unenrollMultipleStudents(String courseId, Set<String> studentIds);

    CourseDTO assignProfessor(String courseId, String professorId);

    CourseDTO removeProfessor(String courseId);

    int getAvailableSlots(String courseId);

    Integer getTotalCreditsForStudent(String studentId);

    Integer getTotalFeesForStudent(String studentId);

    CourseDTO transferStudent(String fromCourseId, String toCourseId, String studentId);
}
