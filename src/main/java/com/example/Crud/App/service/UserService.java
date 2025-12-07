package com.example.Crud.App.service;

import com.example.Crud.App.model.User;
import java.util.List;

public interface UserService {
    User createUser(User user);
    User getUserById(Long id);
    User updateUser(Long id, User user);
    User deleteUser(Long id);
    List<User> getAllUsers();
}

//Think of this interface as a menu in a restaurant.
//
//A menu shows:
//Paneer Tikka
//Pizza
// Dosa
//But the menu does not explain how to cook anything.
//The kitchen (UserServiceImpl) knows the recipe.
//The waiter (Controller) only sees the menu and orders from it.

//
//interface - A contract that contains method names but no logic
//UserService	- Contract for user-related operations
//Methods	- Actions your service must support
//List<User>	- Return many users at once

//🎯 Why Do We Need This Interface?
//Because it gives you:
//✔ 1. Separation of concerns
//Controller calls service, service calls repository.
//✔ 2. Flexibility
//You can create multiple implementations if needed.
//e.g.
//UserServiceImpl for real database
//UserServiceMock for testing
//The controller doesn’t care — it only knows the interface.
//✔ 3. Clean architecture
//Keeps your code organized, scalable, maintainable.