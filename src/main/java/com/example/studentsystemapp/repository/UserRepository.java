package com.example.studentsystemapp.repository;
import com.example.studentsystemapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
//如果没继承@Repository必须加，继承了JpaRepository加不加都行，加了以后报错会更加友好（转换成Spring 通用的数据访问异常）
public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findByUsername(String username);
    boolean existsByUsername(String username);
    List<User> findAllByUsername(String username);
}






/*
@Repository
public interface UserRepository extends JpaRepository<User, Long>  {
    Optional<User> findByUsername(String username);
    boolean existsByUsername(String username);
    List<User> findByRole(String role);
}
*/
