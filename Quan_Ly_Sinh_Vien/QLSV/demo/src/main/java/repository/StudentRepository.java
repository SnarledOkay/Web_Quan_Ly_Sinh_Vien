package repository;

import entities.Enums.Gender;
import entities.Enums.Location;
import entities.Enums.StudentStatus;
import entities.People.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student,String> {
    Student findByUsername(String username);
    long countByMajorIdAndClassYear(String majorId, String year);
    Student findByEmail(String email);

    Student findByPhoneNumber(String phoneNumber);

    List<Student> findByFullNameContainingIgnoreCase(String fullName);

    // Existence checks
    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    boolean existsByPhoneNumber(String phoneNumber);

    // Filter by status
    List<Student> findByStatus(String status);

    // Filter by gender
    List<Student> findByGender(int gender);

    // Filter by scholarship
    List<Student> findByScholarship(int scholarship);

    List<Student> findByScholarshipGreaterThanEqual(int scholarship);

    // Combined filters
    List<Student> findByStatusAndGender(String status, int gender);

    List<Student> findByStatusAndScholarshipGreaterThanEqual(String status, int scholarship);

    // Date range queries
    List<Student> findByDateOfStartBetween(String startDate, String endDate);

    // Custom queries with JPQL
    @Query("SELECT s FROM Student s WHERE s.status = :status AND s.scholarship >= :minScholarship")
    List<Student> findActiveStudentsWithMinScholarship(
            @Param("status") String status,
            @Param("minScholarship") int minScholarship
    );

    @Query("SELECT s FROM Student s WHERE LOWER(s.fullName) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(s.email) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(s.username) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Student> searchStudents(@Param("keyword") String keyword);

    long countByStatusIn(Collection<StudentStatus> statuses);

    @Query("SELECT s FROM Student s WHERE s.locationOfBirth = :location")
    List<Student> findByLocationOfBirth(@Param("location") String location);

    // Native query example for complex operations
    @Query(value = "SELECT * FROM student WHERE YEAR(STR_TO_DATE(date_of_birth, '%Y-%m-%d')) = :year",
            nativeQuery = true)
    List<Student> findByBirthYear(@Param("year") int year);


    @Query("SELECT s FROM Student s WHERE " +
            "(:keyword IS NULL OR " +
            "    LOWER(s.username) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "    LOWER(s.email) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "    LOWER(s.fullName) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
            "AND (:gender IS NULL OR s.gender = :gender) " +
            "AND (:location IS NULL OR s.locationOfBirth = :location) " +
            "AND (:majorId IS NULL OR s.majorId = :majorId)")
    List<Student> findBySearchCriteria(
            @Param("keyword") String keyword,
            @Param("gender") Gender gender,
            @Param("location") Location locationOfBirth,
            @Param("majorId") String majorId
    );
}
