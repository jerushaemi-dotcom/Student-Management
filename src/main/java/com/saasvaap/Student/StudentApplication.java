package com.saasvaap.Student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Optional;

@SpringBootApplication
@Controller
public class StudentApplication {
    @Autowired
    private StudentRepository studentRepository;

	public static void main(String[] args) {
		SpringApplication.run(StudentApplication.class, args);
	}
    @GetMapping("/")
    public String display(){
        Optional<Student> s=studentRepository.findById(1L);
        Student s1 =  s.orElse(null);
        return "Welcome"+s1.name;

    }
    @GetMapping("/student")
    public String getStudent(Model model) {
        Optional<Student> s = studentRepository.findById(1L);
        model.addAttribute("student", s.orElse(null));
        return "student"; // loads student.html
    }

    @PostMapping("/addStudent")
    public String addStudent(Student student) {
        studentRepository.save(student); // Save ID and Name
        return "redirect:/";             // Refresh page
    }

}
