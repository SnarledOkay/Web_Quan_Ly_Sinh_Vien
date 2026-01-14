package service;

import dto.Enrollment.EnrollmentDTO;
import dto.Enrollment.EnrollmentScoreUpdateDTO;
import dto.Enrollment.EnrollmentSearchCriteriaDTO;

import java.util.List;
import java.util.Map;

public interface EnrollmentService {
    EnrollmentDTO updateStudentGrade(String courseId, String studentId, EnrollmentScoreUpdateDTO updateDTO);
    void batchGradeStudents(String courseId, Map<String, EnrollmentScoreUpdateDTO> studentGrades);

    void withdrawStudent(String courseId, String studentId, String reason);

    List<EnrollmentDTO> searchEnrollments(EnrollmentSearchCriteriaDTO criteria);
    List<EnrollmentDTO> getStudentTranscript(String studentId);
    List<EnrollmentDTO> getGradeByCourse(String courseId);

    EnrollmentDTO getEnrollmentDetails(String courseId, String studentId);
    Double calculateStudentGPA(String studentId);

    boolean hasPassedPrerequisite(String studentId, String prerequisiteCourseId);
}
