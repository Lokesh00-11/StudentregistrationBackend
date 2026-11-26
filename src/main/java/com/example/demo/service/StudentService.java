package com.example.demo.service;

import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    public Student registerStudent(Student student) {
        if (studentRepository.existsByRollNo(student.getRollNo())) {
            throw new RuntimeException("Roll number " + student.getRollNo() + " is already registered!");
        }
        if (studentRepository.existsByAdmissionNo(student.getAdmissionNo())) {
            throw new RuntimeException("Admission number " + student.getAdmissionNo() + " is already registered!");
        }
        return studentRepository.save(student);
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    public Student updateStudent(Long id, Student studentDetails) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));

        student.setFirstName(studentDetails.getFirstName());
        student.setLastName(studentDetails.getLastName());
        student.setDepartment(studentDetails.getDepartment());
        student.setSemester(studentDetails.getSemester());
        student.setGpa(studentDetails.getGpa());
        student.setGender(studentDetails.getGender());
        student.setEmail(studentDetails.getEmail());
        student.setPhone(studentDetails.getPhone());
        student.setDob(studentDetails.getDob());
        student.setBloodGroup(studentDetails.getBloodGroup());
        student.setNationality(studentDetails.getNationality());
        student.setFatherName(studentDetails.getFatherName());
        student.setMotherName(studentDetails.getMotherName());
        student.setFatherOccupation(studentDetails.getFatherOccupation());
        student.setParentPhone(studentDetails.getParentPhone());
        student.setAddress(studentDetails.getAddress());
        student.setCity(studentDetails.getCity());
        student.setState(studentDetails.getState());
        student.setPinCode(studentDetails.getPinCode());

        return studentRepository.save(student);
    }
}