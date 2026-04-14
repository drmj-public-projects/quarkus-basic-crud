package service;

import domain.User;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import repository.UserRepository;

import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class UserServiceImpl implements UserService {
    @Inject
    private UserRepository userRepository;

    public void createUser(User user) {
        userRepository.create(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAllUsers();
    }

    public User getUserById(UUID id) {
        return userRepository.findById(id);
    }

    public User updateUser(UUID id, User newData) {
        User user = userRepository.findById(id);

        if (user == null || user.isDeleted()) {
            return null;
        }

        user.setName(newData.getName());
        user.setEmail(newData.getEmail());

        return userRepository.update(user);
    }

    // DELETE (soft delete)
    public void deleteUser(User user) {
        userRepository.delete(user);
    }
}
