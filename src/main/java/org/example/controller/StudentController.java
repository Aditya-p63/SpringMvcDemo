package org.example.controller;

import org.example.entity.Student;
import org.example.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody  Student studentReq){
        Student studeresp = studentService.createStudent(studentReq);
        return ResponseEntity.ok(studeresp);
    }

    @GetMapping("/{id}")
    public ResponseEntity <Student> getStudent(@PathVariable("id") Long id){
        Student studentresp = studentService.getstudent(id);
        if(studentresp==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentresp);
    }

    @GetMapping
    public ResponseEntity <List<Student>>getAll(){
        List<Student> studentresp   = studentService.getAll();
        if(studentresp.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentresp);
    }

}
