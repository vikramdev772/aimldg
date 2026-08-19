package jar.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jar.dto.StudentDTO;
import jar.model.Student;
import jar.repo.StudentRepo;
import jar.services.StudentService;

@RestController
@RequestMapping("/api/v1")
public class St {

    @Autowired
    StudentRepo db;

    private final StudentService studentService;

    @Autowired
    public St(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public Map<Object, Object> m1() {

        Map<Object, Object> res = new HashMap<>();

        res.put("msg", "welcome to get api");
        res.put("status", 200);
        res.put("data", m3());

        return res;
    }

    @PostMapping
    public Map<Object, Object> m2(@RequestBody Student d) {

        Map<Object, Object> res = new HashMap<>();

        Student s = new Student();

        s.setName(d.getName());
        s.setEmail(d.getEmail());
        s.setIp(d.getIp());

        Student saved = db.save(s);

        res.put("msg", "Student Created Successfully");
        res.put("status", 201);
        res.put("id", saved.getId());

        return res;
    }

    public List<Student> m3() {
        return db.findAll();
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<StudentDTO> updateStudent(
            @PathVariable Long id,
            @RequestBody StudentDTO studentDto) {

        StudentDTO updatedStudent = studentService.updateStudent(id, studentDto);

        return ResponseEntity.ok(updatedStudent);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {

        studentService.deleteStudent(id);

        return ResponseEntity.ok("Student Deleted Successfully");
    }

}