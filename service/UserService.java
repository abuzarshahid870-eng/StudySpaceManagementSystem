package service;

import model.User;
import repository.UserRepository;
import java.util.List;
import java.util.Optional;

public class UserService {
    private final UserRepository repo;

    public UserService(UserRepository repo) { this.repo = repo; }

    public void registerUser(User user) {
        repo.save(user);
        System.out.println("Registered: " + user);
    }

    public Optional<User> login(String email, String password) {
        return repo.findByEmail(email)
                   .filter(u -> u.getPassword().equals(password));
    }

    public List<User> getAllUsers() { return repo.findAll(); }

    public void displayAllUsers() {
        List<User> all = repo.findAll();
        if (all.isEmpty()) { System.out.println("No users registered."); return; }
        System.out.println("\n===== All Users =====");
        all.forEach(u -> System.out.println("  " + u));
    }
}
