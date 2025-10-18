
package com.tnsif.placementmanagement.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.tnsif.placementmanagement.entity.Student;
import com.tnsif.placementmanagement.repository.StudentRepository;

// Interface
public interface StudentService {
    List<Student> getAllStudents();
    Student getStudentById(int id);
    Student saveStudent(Student student);
    Student updateStudent(int id, Student student);
    void deleteStudent(int id);
}

// Implementation inside same file
@Service
class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Student getStudentById(int id) {
        return studentRepository.findById(id).orElse(null);
    }

    @Override
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public Student updateStudent(int id, Student student) {
        Student existing = studentRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setName(student.getName());
            existing.setCourse(student.getCourse());
            existing.setQualification(student.getQualification());
            existing.setYear(student.getYear());
            existing.setHallTicketNo(student.getHallTicketNo());
            return studentRepository.save(existing);
        }
        return null; // or throw exception later
    }

    @Override
    public void deleteStudent(int id) {
        studentRepository.deleteById(id);
    }
}