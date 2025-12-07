package com.example.Crud.App.service.impl;

import com.example.Crud.App.model.User;
import com.example.Crud.App.repository.UserRepository;
import com.example.Crud.App.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User createUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        userRepository.delete(user);
        return user;
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    @Override
    public User updateUser(Long id, User user) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        existingUser.setName(user.getName());
        existingUser.setAge(user.getAge());
        existingUser.setNotes(user.getNotes());

        return userRepository.save(existingUser);
    }
}

//Controller → Service → Repository → Database

//✔ @Service
//This tells Spring: “This class contains business logic.”
//Spring will manage it automatically (Dependency Injection).
//✔ implements UserService
//This means: “I am implementing all the methods declared in UserService interface.”
//So this class must contain logic for: createUser, getAllUsers, deleteUser, getUserById, updateUser

//✔ Why we need UserRepository here?
//Because the service layer does NOT talk directly to the database.
//Repository layer (JpaRepository) handles DB operations.
//So service uses repository to: save user, find user, delete user, update user
//Spring automatically passes an object of UserRepository into constructor → dependency injection.