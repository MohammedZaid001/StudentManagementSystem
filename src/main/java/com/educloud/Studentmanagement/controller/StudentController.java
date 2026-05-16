package com.educloud.Studentmanagement.controller;

import com.educloud.Studentmanagement.entity.Student;
import com.educloud.Studentmanagement.service.StudentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    // HOME PAGE

    @GetMapping("/")
    public String homePage(Model model) {

        model.addAttribute("student", new Student());

        model.addAttribute("students",
                studentService.getAllStudents());

        // DYNAMIC AVERAGE ATTENDANCE

        double averageAttendance = 0;

        if(!studentService.getAllStudents().isEmpty()){

            averageAttendance =
                    studentService.getAllStudents()
                            .stream()
                            .mapToDouble(Student::getAttendance)
                            .average()
                            .orElse(0);

        }

        model.addAttribute("averageAttendance",
                String.format("%.1f", averageAttendance));

        return "index";
    }

    // SAVE STUDENT

    @PostMapping("/save")
    public String saveStudent(@ModelAttribute Student student) {

        studentService.saveStudent(student);

        return "redirect:/";
    }

    // DELETE STUDENT

    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {

        studentService.deleteStudent(id);

        return "redirect:/";
    }

    // EDIT STUDENT PAGE

    @GetMapping("/edit/{id}")
    public String editStudent(@PathVariable Long id,
                              Model model){

        Student student =
                studentService.getStudentById(id);

        model.addAttribute("student", student);

        return "edit";

    }

}