package com.example.event.demo.kafka.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.event.demo.kafka.model.User;

@Repository
public interface RepositoryUsers extends JpaRepository<User, Long> {

    // @Query(value = "INSERT INTO USERS (name,status,typ) VALUES
    // (:name,:status,:type)", nativeQuery = true)
    // User insertUsers(
    // @Param("name") String name,
    // @Param("status") String status,
    // @Param("type") String type);

    // @Query(value = "SELECT NAME,STATUS,TYP FROM USERS WHERE (:name)", nativeQuery
    // = true)
    // User selectByname(@Param("name") String name);

    boolean existsByNameIgnoreCase(String name);

    // User updateUsers(Long id, User users);

}
