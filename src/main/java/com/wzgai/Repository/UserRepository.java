//package com.wzgai.Repository;
//
//import java.util.List;
//import java.util.Optional;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Repository;
//
//import com.wzgai.DTO.UserRoleTuple;
//import com.wzgai.Entity.Role;
//import com.wzgai.Entity.User;
//
//@Repository
//public interface UserRepository extends JpaRepository<User,Long> {
//
//	boolean existsByEmail(String email);
//
//	Optional<User> findByEmail(String email);
//
//    boolean existsByUsername(String username);
//
//    @Query("SELECT u FROM User u JOIN u.roles r WHERE u.email = :email AND r = :role")
//    Optional<User> findByEmailAndRoles(@Param("email") String email, @Param("role") Role role);
//    
//    @Query("""
//            SELECT new com.wzgai.DTO.UserRoleTuple(u.username, u.email, r.role)
//            FROM User u 
//            JOIN u.roles r 
//            WHERE u.email = :email
//        """)
//        List<UserRoleTuple> findUserRolesByEmail(@Param("email") String email);
//
//
//}
