package com.library.service;

import com.library.dao.UserDAO;
import com.library.model.User;

import java.util.List;

public class UserService {

    private UserDAO userDAO = new UserDAO();

    public void addUser(User user) {

        if (user == null) {
            System.out.println("User cannot be null!");
            return;
        }

        if (user.getName() == null || user.getName().trim().isEmpty()) {
            System.out.println("Name is required!");
            return;
        }

        if (user.getEmail() == null || user.getEmail().trim().isEmpty()) {
            System.out.println("Email is required!");
            return;
        }

        if (!user.getEmail().contains("@")) {
            System.out.println("Invalid email address!");
            return;
        }

        if (user.getPhone() == null || !user.getPhone().matches("\\d{10}")) {
            System.out.println("Phone number must contain 10 digits!");
            return;
        }

        userDAO.addUser(user);
    }

    public List<User> getAllUsers() {
        return userDAO.getAllUsers();
    }

    public User getUserById(int userId) {

        if (userId <= 0) {
            System.out.println("Invalid user ID!");
            return null;
        }

        return userDAO.getUserById(userId);
    }

    public void updateUser(User user) {

        if (user == null) {
            System.out.println("User cannot be null!");
            return;
        }

        if (user.getUserId() <= 0) {
            System.out.println("Invalid user ID!");
            return;
        }

        if (user.getName() == null || user.getName().trim().isEmpty()) {
            System.out.println("Name is required!");
            return;
        }

        if (user.getEmail() == null ||
                user.getEmail().trim().isEmpty() ||
                !user.getEmail().contains("@")) {
            System.out.println("Invalid email!");
            return;
        }

        if (user.getPhone() == null || !user.getPhone().matches("\\d{10}")) {
            System.out.println("Invalid phone number!");
            return;
        }

        userDAO.updateUser(user);
    }

    public void deleteUser(int userId) {

        if (userId <= 0) {
            System.out.println("Invalid user ID!");
            return;
        }

        userDAO.deleteUser(userId);
    }

}