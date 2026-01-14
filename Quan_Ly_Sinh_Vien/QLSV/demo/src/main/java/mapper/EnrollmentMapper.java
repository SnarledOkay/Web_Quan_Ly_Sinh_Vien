package mapper;

import dto.Enrollment.EnrollmentDTO;
import entities.Enums.ScoreScale;
import entities.Verification.Enrollment;

public class EnrollmentMapper {
    public EnrollmentDTO convertToDTO(Enrollment enrollment){
        return new EnrollmentDTO(enrollment.getEnrollmentId(), enrollment.getStudentId(), enrollment.getCourseId(),
                enrollment.getFinalScore(), enrollment.getScoreScale().getValue(), enrollment.getEndDate(),
                enrollment.getStatus(), enrollment.getProfessorRemark());
    }
}
