package be.ehb.sharehood.sharehood;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return service.registerUser(user);
    }
    @PostMapping("/login")
    public Map<String, Boolean> login(@RequestBody LoginRequest request) {
        boolean success = service.login(request.getEmail(), request.getPassword());
        return Map.of("success", success);
    }

    @GetMapping("/by-email")
    public User getByEmail(@RequestParam String email) {
        return service.findByEmail(email).orElse(null);
    }

}
