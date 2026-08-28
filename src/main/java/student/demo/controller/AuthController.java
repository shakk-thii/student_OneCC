package student.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import student.demo.dto.LoginRequest;
import student.demo.dto.LoginResponse;
import student.demo.entity.User;
import student.demo.repository.UserRepository;
import student.demo.service.AuthService;

import java.util.List;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private UserRepository userRepository;

    // LOGIN
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {

        boolean approved = authService.validate(request.getUsername(), request.getPassword());

        if (approved) {
            return new ResponseEntity<>(
                    new LoginResponse("APPROVED", "Login successful"),
                    HttpStatus.OK);
        }

        return new ResponseEntity<>(
                new LoginResponse("REJECTED", "Invalid username or password"),
                HttpStatus.UNAUTHORIZED);
    }

    // SHOW STORED USERS (proof that only hashes are saved)
    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        return new ResponseEntity<>(userRepository.findAll(), HttpStatus.OK);
    }
}
