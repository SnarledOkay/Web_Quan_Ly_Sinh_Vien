package repository;

import entities.Enums.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import entities.University.StudentClass;

import java.util.Collection;
import java.util.List;

@Repository
public interface StudentClassRepository extends JpaRepository<StudentClass,String> {
    @Query("SELECT c FROM ClassRoom c JOIN c.studentIds s WHERE s = :studentId")
    List<StudentClass> findByStudentIdsContaining(@Param("studentId") String studentId);

    // Find all classes that contain ANY student from the provided list
// AND exclude the target class (so we don't accidentally remove them from the destination)
    @Query("SELECT DISTINCT c FROM StudentClass c JOIN c.studentList s WHERE s IN :studentIds AND c.classId <> :targetClassId")
    List<StudentClass> findClassesContainingStudents(@Param("studentIds") Collection<String> studentIds, @Param("targetClassId") String targetClassId);

    @Query("SELECT c FROM StudentClass c WHERE " +
            "(:classYearId IS NULL OR c.classYearId = :classYearId) AND " +
            "(:majorId IS NULL OR c.majorId = :majorId) AND " +
            "(:professorId IS NULL OR c.professorId = :professorId) AND " +
            "(:status IS NULL OR c.status = :status)")
    List<StudentClass> searchClassesByCriteria(
            @Param("classYearId") String classYearId,
            @Param("majorId") String majorId,
            @Param("professorId") String professorId,
            @Param("status") Status status
    );

    List<StudentClass> findByMajorIdAndStatus(String majorId, Status status);
    int countByProfessorId(String professorId);
    int countByProfessorIdAndStatus(String professorId, Status status);
}
