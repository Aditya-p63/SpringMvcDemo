package org.example.service;

import org.example.entity.Student;
import org.example.repo.StudentRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private StudentRepo studentRepo;

    public StudentService(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }
    public Student createStudent(Student studentreq){
        return  studentRepo.save(studentreq);
    }

    public Student getstudent(Long id){
        return  studentRepo.findById(id);
    }

    public List<Student> getAll(){
        return  studentRepo.findAll();
    }

}
