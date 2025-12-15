package com.saasvaap.Student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {

    @Autowired
    private StudentRepository repo;


    @PostMapping("/register")
    public String saveStudent(@ModelAttribute Student student) {
        repo.save(student);
        return "redirect:/students";
    }

    // ---------- READ ----------
    @GetMapping("/students")
    public String viewStudents(Model model) {
        model.addAttribute("students", repo.findAll());
        return "students";
    }

    // ---------- DELETE ----------
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/students";
    }
    // Show add form
    @GetMapping("/register")
    public String addForm(Model model) {
        model.addAttribute("student", new Student());
        return "student";
    }

    // Edit student
    @GetMapping("/edit/{id}")
    public String editStudent(@PathVariable Long id, Model model) {
        model.addAttribute("student", repo.findById(id).orElse(null));
        return "student";
    }

}
