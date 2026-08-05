package jar.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import jar.dto.StudentDTO;
import jar.model.Student;
import jar.repo.StudentRepo;

@Service
public class StudentService {

    @Autowired
    private StudentRepo db;

    public StudentDTO updateStudent(Long id, StudentDTO studentDto) {

        Student student = db.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Student not found with id: " + id));

        student.setName(studentDto.getName());
        student.setEmail(studentDto.getEmail());
        student.setIp(studentDto.getIp());

        Student updatedStudent = db.save(student);

        StudentDTO response = new StudentDTO();
        response.setName(updatedStudent.getName());
        response.setEmail(updatedStudent.getEmail());
        response.setIp(updatedStudent.getIp());

        return response;
    }

    public void deleteStudent(Long id) {

        Student student = db.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Student not found with id: " + id));

        db.delete(student);
    }
}