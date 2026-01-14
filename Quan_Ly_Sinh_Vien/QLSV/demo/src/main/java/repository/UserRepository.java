package repository;

import entities.Enums.Role;
import entities.People.Student;
import entities.People.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Integer> {
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
    Optional<User> findByPhoneNumber(String phoneNumber);

    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
    boolean existsByPhoneNumber(String phoneNumber);

    @Query("SELECT u FROM User u WHERE u.username = :username AND u.userId != :excludeUserId")
    Optional<User> findByUsernameExcludingUser(@Param("username") String username,
                                               @Param("excludeUserId") String excludeUserId);
    @Query("SELECT u FROM User u WHERE u.email = :email AND u.userId != :excludeUserId")
    Optional<User> findByEmailExcludingUser(@Param("email") String email,
                                            @Param("excludeUserId") String excludeUserId);
    @Query("SELECT u FROM User u WHERE u.phoneNumber = :phoneNumber AND u.userId != :excludeUserId")
    Optional<User> findByPhoneNumberExcludingUser(@Param("phoneNumber") String phoneNumber,
                                                  @Param("excludeUserId") String excludeUserId);

    @Query("SELECT s FROM Student s WHERE s.adminInfoCompleted = false ORDER BY s.createdAt ASC")
    List<Student> findIncompleteProfiles();

    @Query("SELECT u FROM User u JOIN u.roles r WHERE r = :role")
    List<User> findByRole(@Param("role") Role role);

    @Query("SELECT CASE WHEN COUNT(u) > 0 THEN true ELSE false END FROM User u JOIN u.roles r WHERE u.userId = :userId AND r = :role")
    boolean hasRole(@Param("userId") String userId, @Param("role") Role role);

    //Search users by names, email, full name containing keyword
    @Query("SELECT u FROM User u WHERE " +
            "LOWER(u.username) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(u.email) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(u.fullName) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<User> searchUsers(@Param("keyword") String keyword);
    List<User> findByFullNameContainingIgnoreCase(String fullName);
    List<User> findByGender(Integer gender);

    @Query("SELECT COUNT(u) FROM User u JOIN u.roles r WHERE r = :role")
    long countByRole(@Param("role") Role role);

    @Query("SELECT COUNT(u) FROM User u")
    long countAllUsers();

    @Query("SELECT u FROM User u WHERE u.username = :credential OR u.email = :credential")
    Optional<User> findByUsernameOrEmail(@Param("credential") String credential);

    @Query("SELECT CASE WHEN COUNT(u) > 0 THEN true ELSE false END FROM User u WHERE u.username = :credential OR u.email = :credential")
    boolean existsByUsernameOrEmail(@Param("credential") String credential);

    @Query("SELECT u FROM User u WHERE u.userId IN :userIds")
    List<User> findByUserIdIn(@Param("userIds") List<String> userIds);

    void deleteByUserIdIn(List<String> userIds);
}
