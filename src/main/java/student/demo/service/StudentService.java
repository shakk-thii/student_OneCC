package student.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import student.demo.entity.Student;
import student.demo.repository.StudentRepository;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    // GET 1
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // GET 2
    public Student getStudentById(Integer id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    // GET 3 - find a student by email address
    public Student getStudentByEmail(String email) {
        return studentRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    // PUT 1 - replace both fields
    public Student updateStudent(int id, Student student) {

        Student existingStudent = getStudentById(id);

        existingStudent.setName(student.getName());
        existingStudent.setEmail(student.getEmail());

        return studentRepository.save(existingStudent);
    }

    // PUT 2 - replace only the name
    public Student updateStudentName(int id, String name) {

        Student existingStudent = getStudentById(id);

        existingStudent.setName(name);

        return studentRepository.save(existingStudent);
    }

    // PUT 3 - replace only the email
    public Student updateStudentEmail(int id, String email) {

        Student existingStudent = getStudentById(id);

        existingStudent.setEmail(email);

        return studentRepository.save(existingStudent);
    }

    public void deleteStudentById(Integer id) {
        studentRepository.delete(getStudentById(id));
    }
}
