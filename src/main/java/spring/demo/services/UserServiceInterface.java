package spring.demo.services;

import spring.demo.models.User;

import java.util.List;

public interface UserServiceInterface {
    User getUser(String userName);
    List<User> getUsers();
    void createUser(User user);
    void deleteUser(String userName);

}
