package repository;

import entities.University.Major;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MajorRepository extends JpaRepository<Major,String> {

    // Check for duplicates before creation
    boolean existsByMajorId(String majorId);

    // Find all versions of a major (e.g., "Computer Science" might exist for 2023, 2024, 2025)
    List<Major> findByMajorNameContainingIgnoreCase(String majorName);

    // Find specific major for a specific class year
    List<Major> findByClassYearId(String classYearId);

    boolean existsByClassYearIdAndMajorNameIgnoreCase(String classYearId, String majorName);

    @Query(value = """
    SELECT AVG(student_gpa) FROM (
        SELECT 
            SUM(e.final_score * c.credits) / SUM(c.credits) as student_gpa
        FROM enrollment e
        JOIN course c ON e.course_id = c.course_id
        JOIN student s ON e.student_id = s.student_id
        WHERE s.major_id = :majorId 
          AND e.final_score IS NOT NULL
        GROUP BY s.student_id
        HAVING SUM(c.credits) > 0
    ) as calculated_gpas
    """, nativeQuery = true)
    Double calculateAverageGpaForMajor(@Param("majorId") String majorId);
}
