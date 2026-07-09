
package com.scms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.scms.entity.Student;
import com.scms.service.StudentService;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "http://localhost:4200")
public class StudentController {

	@Autowired
 private  StudentService studentService;

   StudentController(StudentService studentService) {
      this.studentService = studentService;
   }

 @PostMapping("/addStudent")
 public Student addStudent(@RequestBody Student student) {
     return studentService.addStudent(student);
 }

 @GetMapping
 public List<Student> getAllStudents() {
     return studentService.getAllStudents();
 }

 @GetMapping("/getStudentById/{id}")
 public ResponseEntity<Student> getStudentById(@PathVariable Integer id) {
     Student student = studentService.getStudentById(id);
     if (student == null) return ResponseEntity.notFound().build();
     return ResponseEntity.ok(student);
 }

 @PutMapping("/updateStudent/{id}")
 public ResponseEntity<Student> updateStudent(@PathVariable Integer id, @RequestBody Student student) {
     Student updated = studentService.updateStudent(id, student);
     if (updated == null) return ResponseEntity.notFound().build();
     return ResponseEntity.ok(updated);
 }

 @DeleteMapping("/{id}")
 public ResponseEntity<String> deleteStudent(@PathVariable Integer id) {
     boolean deleted = studentService.deleteStudent(id);
     if (!deleted) return ResponseEntity.notFound().build();
     return ResponseEntity.ok("Student deleted successfully");
 }

 @GetMapping("/search/{name}")
 public List<Student> searchByName(@PathVariable String name) {
     return studentService.searchByName(name);
 }
}