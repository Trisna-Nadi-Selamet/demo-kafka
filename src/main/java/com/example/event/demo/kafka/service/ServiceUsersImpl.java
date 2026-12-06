package com.example.event.demo.kafka.service;

import java.util.List;
import java.util.Optional;

import javax.transaction.Transactional;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import com.example.event.demo.kafka.model.User;
import com.example.event.demo.kafka.repository.RepositoryUsers;

@Service

public class ServiceUsersImpl {

    private final RepositoryUsers repositoryUsers;
    private final ApplicationEventPublisher eventPublisher;

    public ServiceUsersImpl(RepositoryUsers repositoryUsers, ApplicationEventPublisher eventPublisher) {
        this.repositoryUsers = repositoryUsers;
        this.eventPublisher = eventPublisher;
    }

    @Transactional
    public User createUsers(User users) {

        if (repositoryUsers.existsByNameIgnoreCase(users.getName())) {
            throw new IllegalArgumentException("Already Exist (!)");
        }
        if (!"ACTIVE".equalsIgnoreCase(users.getStatus()) && !"INACTIVE".equalsIgnoreCase(users.getStatus())) {
            throw new IllegalArgumentException("Invalid Users (!)");
        }
        // return repositoryUsers.insertUsers(users.getName(), users.getStatus(),
        // users.getTyp());
        return repositoryUsers.save(users);
    }

    @Transactional
    public User updateUsers(Long id, User users) {
        Optional<User> optionalUser = repositoryUsers.findById(id);
        if (!optionalUser.isPresent()) {
            throw new IllegalArgumentException("User Not Found (!)");
        }
        User existingUser = optionalUser.get();
        existingUser.setName(users.getName());
        existingUser.setStatus(users.getStatus());
        existingUser.setTyp(users.getTyp());

        return repositoryUsers.save(existingUser);
    }

}
