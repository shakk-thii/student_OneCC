package student.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import student.demo.entity.User;
import student.demo.repository.UserRepository;
import student.demo.util.HashUtil;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    public boolean validate(String username, String password) {

        if (username == null || password == null) {
            return false;
        }

        String incomingUsernameHash = HashUtil.sha256(username);
        String incomingPasswordHash = HashUtil.sha256(password);

        Optional<User> found = userRepository.findByUsernameHash(incomingUsernameHash);

        if (found.isEmpty()) {
            return false;
        }

        User storedUser = found.get();

        boolean usernameMatches = storedUser.getUsernameHash().equals(incomingUsernameHash);
        boolean passwordMatches = storedUser.getPasswordHash().equals(incomingPasswordHash);

        return usernameMatches && passwordMatches;
    }
}
