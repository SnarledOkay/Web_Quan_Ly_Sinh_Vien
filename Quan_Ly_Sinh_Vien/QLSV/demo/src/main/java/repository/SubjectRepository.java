package repository;

import entities.University.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubjectRepository extends JpaRepository<Subject,String> {

    @Query("SELECT s FROM Subject s WHERE " +
            "(:keyword IS NULL OR LOWER(s.subjectName) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "                  OR LOWER(s.subjectId) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
            "AND (:departmentId IS NULL OR s.departmentId = :departmentId) " +
            "AND (:minCredit IS NULL OR s.credit >= :minCredit) " +
            "AND (:maxCredit IS NULL OR s.credit <= :maxCredit)")
    List<Subject> findBySearchCriteria(
            @Param("keyword") String keyword,
            @Param("departmentId") String departmentId,
            @Param("minCredit") Integer minCredit,
            @Param("maxCredit") Integer maxCredit
    );

    @Query("SELECT s FROM Subject s WHERE :subjectId MEMBER OF s.prerequisiteSubjectIds")
    List<Subject> findSubjectsRequiringThis(@Param("subjectId") String subjectId);

    @Query("SELECT CASE WHEN COUNT(s) > 0 THEN true ELSE false END " +
            "FROM Subject s WHERE :subjectId MEMBER OF s.prerequisiteSubjectIds")
    boolean isPrerequisiteForOtherSubjects(@Param("subjectId") String subjectId);

    boolean existsByDepartmentIdAndSubjectNameIgnoreCase(String departmentId, String subjectName);
}
