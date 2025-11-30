package be.ehb.sharehood.sharehood;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public User registerUser(User user) {
        // simple rule: email must be unique
        Optional<User> existing = repository.findByEmail(user.getEmail());

        if (existing.isPresent()) {
            throw new IllegalArgumentException("Email already in use");
        }

        return repository.save(user);
    }

    public List<String> getAllEmailsUppercase() {
        return repository.findAll()
                .stream()
                .map(User::getEmail)
                .map(String::toUpperCase)
                .collect(Collectors.toList());
    }
}
