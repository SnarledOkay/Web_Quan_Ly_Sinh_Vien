package repository;

import entities.Enums.ScoreScale;
import entities.Enums.EnrollmentStatus;
import entities.Verification.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment,Integer> {
    Optional<Enrollment> findByStudentIdAndCourseId(String studentId, String courseId);
    boolean existsByStudentIdAndCourseId(String studentId, String courseId);

    List<Enrollment> findByStudentIdOrderByEndDateDesc(String studentId);
    List<Enrollment> findByCourseId(String courseId);
    List<Enrollment> findByStudentId(String studentId);

    List<Enrollment> findByStudentIdAndStatus(String studentId, EnrollmentStatus status);
    boolean existsByStudentIdAndCourseIdAndStatus(String studentId, String courseId, EnrollmentStatus status);
    long countByCourseIdAndStatus(String courseId, EnrollmentStatus status);

    @Query("SELECT e FROM Enrollment e WHERE e.courseId = :courseId AND e.finalScore IS NULL")
    List<Enrollment> findUngradedStudents(@Param("courseId") String courseId);

    @Query("SELECT AVG(e.finalScore) FROM Enrollment e WHERE e.courseId = :courseId AND e.finalScore IS NOT NULL")
    Double getAverageScoreByCourseId(@Param("courseId") String courseId);

    @Query("SELECT e FROM Enrollment e WHERE e.courseId = :courseId AND (e.status = 'FAILED' OR e.finalScore < 5.0)")
    List<Enrollment> findFailedStudents(@Param("courseId") String courseId);

    @Modifying
    void deleteByStudentId(String studentId);

    @Modifying
    void deleteByCourseId(String courseId);

    @Query("SELECT COALESCE(SUM(c.credits), 0) " +
            "FROM Enrollment e " +
            "JOIN Course c ON e.courseId = c.courseId " + // Join to get Course details
            "WHERE e.studentId = :studentId " +
            "AND (e.status = 'PASSED') " +     // CRITICAL: Only count courses they actually passed
            "AND c.majorId = :majorId")        // Filter: Course Major must match Input Major
    Integer countMajorCredits(
            @Param("studentId") String studentId,
            @Param("majorId") String majorId
    );

    @Query("SELECT e FROM Enrollment e WHERE " +
            "(:studentId IS NULL OR e.studentId = :studentId) AND " +
            "(:courseId IS NULL OR e.courseId = :courseId) AND " +
            "(:scoreScale IS NULL OR e.scoreScale = :scoreScale) AND " +
            "(:status IS NULL OR e.status = :status) AND " +
            // Lower Limit Logic (Score >= Limit)
            "(:lowerLimitScore IS NULL OR e.finalScore >= :lowerLimitScore) AND " +
            // Upper Limit Logic (Score <= Limit)
            "(:upperLimitScore IS NULL OR e.finalScore <= :upperLimitScore)")
    List<Enrollment> findByCriteria(
            @Param("studentId") String studentId,
            @Param("courseId") String courseId,
            @Param("scoreScale") ScoreScale scoreScale,
            @Param("status") EnrollmentStatus status,
            @Param("lowerLimitScore") Double lowerLimitScore,
            @Param("upperLimitScore") Double upperLimitScore
    );
}
