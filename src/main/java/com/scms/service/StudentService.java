
package com.scms.service;

import com.scms.dto.DashboardResponse;
import com.scms.entity.Student;
import com.scms.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {

	@Autowired
   private StudentRepository studentRepository;

   StudentService(StudentRepository studentRepository) {
      this.studentRepository = studentRepository;
   }

 public Student addStudent(Student student) {
     return studentRepository.save(student);
 }

 public List<Student> getAllStudents() {
     return studentRepository.findAll();
 }

 public Student getStudentById(Integer id) {
     return studentRepository.findById(id).orElse(null);
 }

 public Student updateStudent(Integer id, Student updated) {
     Student existing = studentRepository.findById(id).orElse(null);
     if (existing == null) return null;

     existing.setName(updated.getName());
     existing.setEmail(updated.getEmail());
     existing.setMobileNumber(updated.getMobileNumber());
     existing.setCourse(updated.getCourse());
     existing.setAddress(updated.getAddress());
     existing.setGender(updated.getGender());
     existing.setDob(updated.getDob());

     return studentRepository.save(existing);
 }

 public boolean deleteStudent(Integer id) {
     if (!studentRepository.existsById(id)) return false;
     studentRepository.deleteById(id);
     return true;
 }

 public List<Student> searchByName(String name) {
     return studentRepository.findByNameContainingIgnoreCase(name);
 }

 public DashboardResponse getDashboardStats() {
     List<Student> all = studentRepository.findAll();
     long totalStudents = all.size();
     long totalCourses = all.stream().map(Student::getCourse).distinct().collect(Collectors.toList()).size();
     long totalMale = studentRepository.countByGenderIgnoreCase("Male");
     long totalFemale = studentRepository.countByGenderIgnoreCase("Female");
     return new DashboardResponse(totalStudents, totalCourses, totalMale, totalFemale);
 }
}
