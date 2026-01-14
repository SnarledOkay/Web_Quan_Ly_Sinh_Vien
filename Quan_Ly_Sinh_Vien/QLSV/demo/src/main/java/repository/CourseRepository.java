package repository;

import entities.Enums.Weekday;
import entities.University.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course,String> {
    @Query("SELECT c FROM Course c JOIN c.studentIds s WHERE s = :studentId")
    List<Course> findByStudentIdsContaining(@Param("studentId") String studentId);

    boolean existsByCourseId(String courseId);
    boolean existsByCourseNameIgnoreCase(String courseName);
    boolean existsByCourseIdAndCourseIdNot(String courseId, String excludeCourseId);
    boolean existsByCourseNameIgnoreCaseAndCourseIdNot(String courseName, String excludeCourseId);
    boolean existsByCourseName(String courseName);


    List<Course> findByProfessorId(String professorId);

    List<Course> findByWeekday(Weekday weekday);

    List<Course> findByCredit(Integer credit);

    List<Course> findByCreditBetween(Integer minCredit, Integer maxCredit);

    List<Course> findByAdmissionFeeLessThanEqual(Integer maxFee);

    List<Course> findByAdmissionFeeBetween(Integer minFee, Integer maxFee);

    List<Course> findByCourseNameContainingIgnoreCase(String courseName);

    List<Course> findByProfessorIdAndWeekday(String professorId, Weekday weekday);

    @Query("SELECT CASE WHEN COUNT(c) > 0 THEN true ELSE false END FROM Course c " +
            "WHERE c.courseId = :courseId AND :studentId MEMBER OF c.studentList")
    boolean isStudentEnrolled(@Param("courseId") String courseId, @Param("studentId") String studentId);

    @Query("SELECT c FROM Course c WHERE :studentId MEMBER OF c.studentList")
    List<Course> findByStudentListContaining(@Param("studentId") String studentId);

    @Query("SELECT c FROM Course c WHERE :studentId MEMBER OF c.studentList AND c.professorId = :professorId")
    List<Course> findByStudentAndProfessor(@Param("studentId") String studentId, @Param("professorId") String professorId);

    @Query("SELECT c FROM Course c WHERE SIZE(c.studentList) < c.capacity")
    List<Course> findCoursesWithAvailableSlots();

    @Query("SELECT c FROM Course c WHERE SIZE(c.studentList) >= c.capacity")
    List<Course> findFullCourses();

    @Query("SELECT c FROM Course c WHERE SIZE(c.studentList) = 0")
    List<Course> findEmptyCourses();

    // getTotalCreditsForStudent
    @Query("SELECT COALESCE(SUM(c.credits), 0) FROM Course c WHERE :studentId MEMBER OF c.studentList")
    Integer sumCreditsForStudent(@Param("studentId") String studentId);

    // getTotalFeesForStudent
    @Query("SELECT COALESCE(SUM(c.admissionFee), 0) FROM Course c WHERE :studentId MEMBER OF c.studentList")
    Integer sumFeesForStudent(@Param("studentId") String studentId);

    @Query("SELECT c FROM Course c WHERE c.professorId = :professorId AND :studentId MEMBER OF c.studentList")
    List<Course> findStudentCoursesByProfessor(@Param("studentId") String studentId, @Param("professorId") String professorId);

    @Query("SELECT COUNT(s) FROM Course c JOIN c.studentList s WHERE c.courseId = :courseId")
    int countStudentsInCourse(@Param("courseId") String courseId);

    @Query("SELECT c FROM Course c WHERE c.professorId IS NULL")
    List<Course> findCoursesWithoutProfessor();

    @Query("SELECT c FROM Course c WHERE SIZE(c.studentList) >= :minStudents")
    List<Course> findCoursesWithMinimumStudents(@Param("minStudents") int minStudents);

    @Query("SELECT c FROM Course c WHERE c.weekday = :weekday AND c.startTime = :startTime")
    List<Course> findBySchedule(@Param("weekday") Weekday weekday, @Param("startTime") LocalTime startTime);

    @Query("SELECT c FROM Course c WHERE c.startDate >= :startDate AND c.endDate <= :endDate")
    List<Course> findCoursesInDateRange(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);

    List<Course> findByStartDateGreaterThanEqual(LocalDate startDate);

    List<Course> findByEndDateLessThanEqual(LocalDate endDate);

    @Query("SELECT SUM(c.credit) FROM Course c WHERE :studentId MEMBER OF c.studentList")
    Integer getTotalCreditsForStudent(@Param("studentId") String studentId);

    @Query("SELECT SUM(c.admissionFee) FROM Course c WHERE :studentId MEMBER OF c.studentList")
    Integer getTotalFeesForStudent(@Param("studentId") String studentId);

    @Query("SELECT c FROM Course c WHERE c.courseId <> :courseId " +
            "AND c.weekday = :weekday " +
            "AND c.startDate <= :endDate AND c.endDate >= :startDate " +
            "AND c.startTime < :endTime " +
            "AND FUNCTION('ADDTIME', c.startTime, FUNCTION('SEC_TO_TIME', c.durationMinute * 60)) > :startTime")
    List<Course> findOverlappingCourses(
            @Param("courseId") String courseId,
            @Param("weekday") Weekday weekday,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate,
            @Param("startTime") LocalTime startTime,
            @Param("endTime") LocalTime endTime);

    @Query("SELECT c FROM Course c WHERE c.professorId = :professorId " +
            "AND c.courseId <> :excludeCourseId " +
            "AND c.weekday = :weekday " +
            "AND c.startDate <= :endDate AND c.endDate >= :startDate " +
            "AND c.startTime < :endTime " +
            "AND FUNCTION('ADDTIME', c.startTime, FUNCTION('SEC_TO_TIME', c.durationMinute * 60)) > :startTime")
    List<Course> findProfessorScheduleConflicts(
            @Param("professorId") String professorId,
            @Param("excludeCourseId") String excludeCourseId,
            @Param("weekday") Weekday weekday,
            @Param("startDate") LocalDate startDate, // Added
            @Param("endDate") LocalDate endDate,     // Added
            @Param("startTime") LocalTime startTime,
            @Param("endTime") LocalTime endTime);

    @Query("SELECT c FROM Course c WHERE :studentId MEMBER OF c.studentList " +
            "AND c.courseId <> :excludeCourseId " +
            "AND c.weekday = :weekday " +
            "AND (c.startTime < :inputEndTime AND c.endTime > :inputStartTime)")
    List<Course> findStudentScheduleConflicts(
            @Param("studentId") String studentId,
            @Param("excludeCourseId") String excludeCourseId,
            @Param("weekday") Weekday weekday,
            @Param("inputStartTime") LocalTime startTime,
            @Param("inputEndTime") LocalTime endTime
    );

    @Query("SELECT CASE WHEN COUNT(c) > 0 THEN true ELSE false END FROM Course c " +
            "WHERE c.professorId = :professorId " +
            "AND c.courseId <> :excludeCourseId " +
            "AND c.weekday = :weekday " +
            "AND c.startDate <= :endDate AND c.endDate >= :startDate " +
            "AND ((c.startTime <= :startTime AND :startTime < FUNCTION('ADDTIME', c.startTime, FUNCTION('SEC_TO_TIME', c.durationMinute * 60))) " +
            "OR (c.startTime < :endTime AND :endTime <= FUNCTION('ADDTIME', c.startTime, FUNCTION('SEC_TO_TIME', c.durationMinute * 60))) " +
            "OR (:startTime <= c.startTime AND c.startTime < :endTime))")
    boolean existsProfessorScheduleConflict(
            @Param("professorId") String professorId,
            @Param("excludeCourseId") String excludeCourseId,
            @Param("weekday") Weekday weekday,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate,
            @Param("startTime") LocalTime startTime,
            @Param("endTime") LocalTime endTime);

    @Query("SELECT CASE WHEN COUNT(c) > 0 THEN true ELSE false END FROM Course c " +
            "WHERE :studentId MEMBER OF c.studentList " +
            "AND c.courseId <> :excludeCourseId " +
            "AND c.weekday = :weekday " +
            "AND c.startDate <= :endDate AND c.endDate >= :startDate " +
            "AND c.startTime < :endTime " +
            "AND FUNCTION('ADDTIME', c.startTime, FUNCTION('SEC_TO_TIME', c.durationMinute * 60)) > :startTime")
    boolean existsStudentScheduleConflict(
            @Param("studentId") String studentId,
            @Param("excludeCourseId") String excludeCourseId,
            @Param("weekday") Weekday weekday,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate,
            @Param("startTime") LocalTime startTime,
            @Param("endTime") LocalTime endTime);

    boolean existsByProfessorIdAndWeekdayAndStartTime(String professorId, Weekday weekday, LocalTime startTime);

    @Query("SELECT c FROM Course c WHERE " +
            "(:keyword IS NULL OR c.subjectId IN " +
            "    (SELECT s.subjectId FROM Subject s WHERE LOWER(s.subjectName) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
            ") " +
            "AND (:majorId IS NULL OR c.majorId = :majorId) " +
            "AND (:subjectId IS NULL OR c.subjectId = :subjectId) " +
            "AND (:semesterId IS NULL OR c.semesterId = :semesterId) " +
            "AND (:professorId IS NULL OR c.professorId = :professorId) " +
            "AND (:weekday IS NULL OR c.weekday = :weekday) " +
            "AND (:fromTime IS NULL OR c.startTime >= :fromTime) " +
            "AND (:fromDate IS NULL OR c.startDate >= :fromDate) " +
            "AND (:endDate IS NULL OR c.endDate <= :endDate) " +
            "AND (:hasAvailableSlots IS NULL OR " +
            "    (:hasAvailableSlots = true AND SIZE(c.studentList) < c.capacity) OR " +
            "    (:hasAvailableSlots = false AND SIZE(c.studentList) >= c.capacity))")
    List<Course> findBySearchCriteria(
            @Param("keyword") String keyword,
            @Param("majorId") String majorId,
            @Param("subjectId") String subjectId,
            @Param("semesterId") String semesterId,
            @Param("professorId") String professorId,
            @Param("weekday") Weekday weekday,
            @Param("fromTime") LocalTime fromTime,
            @Param("fromDate") LocalDate fromDate,
            @Param("endDate") LocalDate endDate,
            @Param("hasAvailableSlots") Boolean hasAvailableSlots
    );

    List<Course> findByMajorId(String majorId);
    List<Course> findBySubjectId(String subjectId);
    List<Course> findBySemesterId(String semesterId);
    boolean existsBySubjectId(String subjectId);
    List<Course> findBySubjectIdAndSemesterId(String subjectId, String semesterId);
}
