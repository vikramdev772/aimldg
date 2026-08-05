package jar.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jar.dto.UserDTO;
import jar.model.Student;
import jar.repo.StudentRepo;

@RestController
@RequestMapping("/api/v1")
public class St {

    @Autowired
    StudentRepo db;

    @GetMapping
    public Map<Object, Object> m1() {
        Map<Object, Object> res = new HashMap<>();
        res.put("msg", "welcome to get api");
        res.put("status", 200);
        return res;
    }

    // PUT API - Update Student
    @PutMapping("/update/{id}")
    public UserDTO updateStudent(
            @PathVariable("id") Long id,
            @RequestBody UserDTO userDto) {

        Student student = db.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
        
        // Update data
        student.setName(userDto.getName());
        student.setEmail(userDto.getEmail());
        student.setIp(userDto.getIp());
        
        // Save into database
        Student updatedStudent = db.save(student);

        // Response DTO
        UserDTO responseDto = new UserDTO();
        responseDto.setId(updatedStudent.getId());
        responseDto.setName(updatedStudent.getName());
        responseDto.setEmail(updatedStudent.getEmail());
        responseDto.setIp(updatedStudent.getIp());

        return responseDto;
    }

    // DELETE API - Delete Student
    @DeleteMapping("/delete/{id}")
    public HashMap<String, Object> deleteStudent(@PathVariable("id") Long id) {

        db.deleteById(id);

        HashMap<String, Object> res = new HashMap<>();
        res.put("status", "success");
        res.put("message", "Student deleted successfully");
        res.put("id", id);

        return res;
    }
}