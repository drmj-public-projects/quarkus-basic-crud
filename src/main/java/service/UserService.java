package service;

import domain.User;

import java.util.List;
import java.util.UUID;

public interface UserService {
    public void createUser(User user);

    public List<User> getAllUsers();

    public User getUserById(UUID id);

    public User updateUser(UUID id, User newData);

    public void deleteUser(UUID id);
}
