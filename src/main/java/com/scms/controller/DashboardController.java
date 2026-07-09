
package com.scms.controller;

import com.scms.dto.DashboardResponse;
import com.scms.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dashboard")
@CrossOrigin(origins = "http://localhost:4200")
public class DashboardController {

	@Autowired
 private  StudentService studentService;

 DashboardController(StudentService studentService) {
  this.studentService = studentService;
 }

 @GetMapping
 public DashboardResponse getStats() {
     return studentService.getDashboardStats();
 }
}
