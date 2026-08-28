package student.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import student.demo.entity.Student;
import student.demo.service.StudentService;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // CREATE STUDENT
    @PostMapping("/create")
    public ResponseEntity<Student> createUser(@RequestBody Student student) {
        Student createdStudent = studentService.createStudent(student);
        return new ResponseEntity<>(createdStudent, HttpStatus.CREATED);
    }

    // GET 1 - ALL STUDENTS
    @GetMapping
    public ResponseEntity<List<Student>> getStudents() {
        return new ResponseEntity<>(studentService.getAllStudents(), HttpStatus.OK);
    }

    // GET 2 - STUDENT BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable int id) {
        try {
            return new ResponseEntity<>(studentService.getStudentById(id), HttpStatus.OK);
        } catch (RuntimeException exception) {
            return ResponseEntity.notFound().build();
        }
    }

    // GET 3 - STUDENT BY EMAIL
    @GetMapping("/email/{email}")
    public ResponseEntity<Student> getStudentByEmail(@PathVariable String email) {
        try {
            return new ResponseEntity<>(studentService.getStudentByEmail(email), HttpStatus.OK);
        } catch (RuntimeException exception) {
            return ResponseEntity.notFound().build();
        }
    }

    // PUT 1 - UPDATE THE WHOLE STUDENT
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable int id,
            @RequestBody Student student) {

        try {
            return new ResponseEntity<>(studentService.updateStudent(id, student), HttpStatus.OK);
        } catch (RuntimeException exception) {
            return ResponseEntity.notFound().build();
        }
    }

    // PUT 2 - UPDATE ONLY THE NAME
    @PutMapping("/{id}/name")
    public ResponseEntity<Student> updateStudentName(
            @PathVariable int id,
            @RequestBody Student student) {

        try {
            return new ResponseEntity<>(
                    studentService.updateStudentName(id, student.getName()), HttpStatus.OK);
        } catch (RuntimeException exception) {
            return ResponseEntity.notFound().build();
        }
    }

    // PUT 3 - UPDATE ONLY THE EMAIL
    @PutMapping("/{id}/email")
    public ResponseEntity<Student> updateStudentEmail(
            @PathVariable int id,
            @RequestBody Student student) {

        try {
            return new ResponseEntity<>(
                    studentService.updateStudentEmail(id, student.getEmail()), HttpStatus.OK);
        } catch (RuntimeException exception) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE STUDENT
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudentById(@PathVariable int id) {
        try {
            studentService.deleteStudentById(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException exception) {
            return ResponseEntity.notFound().build();
        }
    }
}
