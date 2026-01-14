package service.impl;

import dto.Enrollment.EnrollmentDTO;
import dto.Enrollment.EnrollmentScoreUpdateDTO;
import dto.Enrollment.EnrollmentSearchCriteriaDTO;
import entities.Enums.ScoreScale;
import entities.Enums.Status;
import entities.Enums.EnrollmentStatus;
import entities.University.Course;
import entities.Verification.Enrollment;
import mapper.EnrollmentMapper;
import org.springframework.stereotype.Service;
import repository.CourseRepository;
import repository.EnrollmentRepository;
import repository.StudentRepository;
import service.EnrollmentService;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class EnrollmentServiceImpl implements EnrollmentService {
    private EnrollmentRepository enrollmentRepository ;
    private EnrollmentMapper enrollmentMapper ;
    private StudentRepository studentRepository ;
    private CourseRepository courseRepository ;

    @Override
    public EnrollmentDTO updateStudentGrade(String courseId, String studentId, EnrollmentScoreUpdateDTO updateDTO) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course cannot be found"));
        if(updateDTO.getFinalScore() > updateDTO.getScoreScale()){
            throw new IllegalStateException("Final score exceeds score limit");
        }

        Optional<Enrollment> enrollment = enrollmentRepository.findByStudentIdAndCourseId(studentId,courseId);
        if(enrollment.isEmpty()) throw new IllegalStateException("Student is not enrolled in this course");
        Enrollment updatedEnrollment = enrollment.get();

        updatedEnrollment.setFinalScore(updateDTO.getFinalScore());
        if(updateDTO.getScoreScale() == 4) updatedEnrollment.setScoreScale(ScoreScale.SCALE_4);
        else if(updateDTO.getScoreScale() == 10) updatedEnrollment.setScoreScale(ScoreScale.SCALE_10);
        else updatedEnrollment.setScoreScale(ScoreScale.SCALE_100);
        updatedEnrollment.setProfessorRemark(updateDTO.getProfessorRemark());

        if(updateDTO.getFinalScore()*2 < updateDTO.getScoreScale()) updatedEnrollment.setStatus(EnrollmentStatus.FAILED);
        else updatedEnrollment.setStatus(EnrollmentStatus.PASSED);

        Enrollment savedEnrollment = enrollmentRepository.save(updatedEnrollment);
        return enrollmentMapper.convertToDTO(savedEnrollment);
    }

    @Override
    public void batchGradeStudents(String courseId, Map<String, EnrollmentScoreUpdateDTO> studentGrades) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course cannot be found"));
        for(Map.Entry<String,EnrollmentScoreUpdateDTO> entry:studentGrades.entrySet()){
            String studentId = entry.getKey() ;
            EnrollmentScoreUpdateDTO scoreDTO = entry.getValue();

            Optional<Enrollment> enrollment = enrollmentRepository.findByStudentIdAndCourseId(studentId,courseId);
            if(enrollment.isEmpty()){
                System.out.println("Student " + studentId + " is not enrolled in this ");
                continue;
            }
            if(scoreDTO.getFinalScore() > scoreDTO.getScoreScale()){
                System.out.println("Final score for student " + studentId + " exceeds its scale");
                continue;
            }
            Enrollment updatedEnrollment = enrollment.get();

            updatedEnrollment.setFinalScore(scoreDTO.getFinalScore());
            if(scoreDTO.getScoreScale() == 4) updatedEnrollment.setScoreScale(ScoreScale.SCALE_4);
            else if(scoreDTO.getScoreScale() == 10) updatedEnrollment.setScoreScale(ScoreScale.SCALE_10);
            else updatedEnrollment.setScoreScale(ScoreScale.SCALE_100);

            if(scoreDTO.getFinalScore() * 2 < scoreDTO.getScoreScale()) updatedEnrollment.setStatus(EnrollmentStatus.FAILED);
            else updatedEnrollment.setStatus(EnrollmentStatus.PASSED);

            Enrollment savedEnrollment = enrollmentRepository.save(updatedEnrollment);
        }
    }

    @Override
    public List<EnrollmentDTO> searchEnrollments(EnrollmentSearchCriteriaDTO criteria) {
        Double lowerScore = 0.0, upperScore = 100.0 ;
        if(criteria.getLowerLimitScore() != null) lowerScore = Math.max(lowerScore, criteria.getLowerLimitScore()) ;
        if(criteria.getScoreScale() != null){
            int scoreScale = criteria.getScoreScale().getValue() ;
            if(criteria.getUpperLimitScore() != null) upperScore = Math.min(upperScore,scoreScale) ;
        }
        List<Enrollment> satisfactoryEnrollments = enrollmentRepository.findByCriteria(criteria.getStudentId(), criteria.getCourseId(),criteria.getScoreScale(),
                criteria.getStatus(), lowerScore, upperScore);
        return satisfactoryEnrollments.stream().map(enrollmentMapper::convertToDTO).toList();
    }

    @Override
    public EnrollmentDTO getEnrollmentDetails(String courseId, String studentId) {
        Optional<Enrollment> enrollment = enrollmentRepository.findByStudentIdAndCourseId(studentId,courseId);
        if(enrollment.isEmpty()) throw new RuntimeException("Student is not enrolled in this course");
        Enrollment checkedEnrollment = enrollment.get() ;
        return enrollmentMapper.convertToDTO(checkedEnrollment);
    }

    @Override
    public void withdrawStudent(String courseId, String studentId, String reason) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course cannot be found"));
        if(!course.getStatus().equals(Status.ACTIVE) || !course.getStatus().equals(Status.UPCOMING)){
            throw new IllegalStateException("Information related to this course can no longer be modified");
        }

        Optional<Enrollment> enrollment = enrollmentRepository.findByStudentIdAndCourseId(studentId,courseId);
        if(enrollment.isEmpty()) throw new IllegalStateException("Student is not enrolled in this course");
        Enrollment updatedEnrollment = enrollment.get() ;

        updatedEnrollment.setStatus(EnrollmentStatus.WITHDRAWN);
        updatedEnrollment.setEndDate(LocalDate.now());
        updatedEnrollment.setProfessorRemark(reason);

        updatedEnrollment.setScoreScale(ScoreScale.SCALE_0);
        updatedEnrollment.setFinalScore(0.0);

        Enrollment savedEnrollment = enrollmentRepository.save(updatedEnrollment);
    }

    @Override
    public boolean hasPassedPrerequisite(String studentId, String prerequisiteCourseId) {
        Optional<Enrollment> enrollment = enrollmentRepository.findByStudentIdAndCourseId(studentId,prerequisiteCourseId);
        if(enrollment.isEmpty()) throw new RuntimeException("Student is not enrolled in the prerequisite course");
        Enrollment checkedEnrollment = enrollment.get();
        return checkedEnrollment.getStatus().equals(EnrollmentStatus.PASSED);
    }

    @Override
    public List<EnrollmentDTO> getStudentTranscript(String studentId) {

    }

    @Override
    public List<EnrollmentDTO> getGradeByCourse(String courseId) {
        List<Enrollment> enrollments = enrollmentRepository.findByCourseId(courseId) ;
        return enrollments.stream().map(enrollmentMapper::convertToDTO).toList();
    }

    @Override
    public Double calculateStudentGPA(String studentId) {
        List<Enrollment> enrollments = enrollmentRepository.findByStudentId(studentId);

        double totalQualityPoint = 0.0 ;
        int totalCredits = 0 ;

        for(Enrollment enrollment:enrollments){
            if(enrollment.getFinalScore() == null || enrollment.getStatus().equals(EnrollmentStatus.WITHDRAWN)){
                continue;
            }
            Optional<Course> course = courseRepository.findById(enrollment.getCourseId());
            if(course.isEmpty()) continue;
            Course checkedCourse = course.get() ;

            Integer credits = checkedCourse.getCredit() ;
            if(credits == null || credits == 0) continue;

            double standardizedScore = standardizeScore(enrollment.getFinalScore(),enrollment.getScoreScale());

            totalQualityPoint += standardizedScore*credits ;
            totalCredits += credits ;
        }

        if(totalCredits == 0) return null ;
        double currentGPA = totalQualityPoint / totalCredits ;
        return Math.round(currentGPA*100.0)/ 100.0 ;
    }

    private double standardizeScore(Double score, ScoreScale scale){
        if(scale.equals(ScoreScale.SCALE_0)) return 0.0;
        if(scale.equals(ScoreScale.SCALE_4)) return score ;
        else if(scale.equals(ScoreScale.SCALE_10)){
            return (score * 10.0)/4.0 ;
        }
        else{
            return (score * 100.0)/4.0 ;
        }
    }
}
