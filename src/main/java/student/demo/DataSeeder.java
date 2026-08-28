package student.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import student.demo.entity.Student;
import student.demo.entity.User;
import student.demo.repository.StudentRepository;
import student.demo.repository.UserRepository;
import student.demo.util.HashUtil;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public void run(String... args) {

        userRepository.save(new User(
                HashUtil.sha256("admin"),
                HashUtil.sha256("admin123")));

        userRepository.save(new User(
                HashUtil.sha256("shakthi"),
                HashUtil.sha256("secret123")));

        userRepository.save(new User(
                HashUtil.sha256("mentor"),
                HashUtil.sha256("pass456")));

        studentRepository.save(new Student("Arun Kumar", "arun@example.com"));
        studentRepository.save(new Student("Divya R", "divya@example.com"));

        System.out.println("Seeded " + userRepository.count() + " users and "
                + studentRepository.count() + " students.");
    }
}
