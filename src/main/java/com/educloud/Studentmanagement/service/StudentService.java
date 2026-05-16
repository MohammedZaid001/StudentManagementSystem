package com.educloud.Studentmanagement.service;

import com.educloud.Studentmanagement.entity.Student;
import com.educloud.Studentmanagement.repository.StudentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // SAVE STUDENT

    public void saveStudent(Student student) {

        // NAME FORMAT
        // Mohammed Zaid

        if(student.getName() != null){

            String[] words =
                    student.getName().toLowerCase().trim().split("\\s+");

            StringBuilder formattedName = new StringBuilder();

            for(String word : words){

                if(!word.isEmpty()){

                    formattedName.append(
                            Character.toUpperCase(word.charAt(0))
                    );

                    formattedName.append(
                            word.substring(1)
                    );

                    formattedName.append(" ");
                }

            }

            student.setName(
                    formattedName.toString().trim()
            );
        }

        // DEPARTMENT UPPERCASE

        if(student.getDepartment() != null){

            student.setDepartment(
                    student.getDepartment().toUpperCase().trim()
            );

        }

        // COURSE CLEANUP

        if(student.getCourse() != null){

            student.setCourse(
                    student.getCourse().trim()
            );

        }

        // EMAIL LOWERCASE

        if(student.getEmail() != null){

            student.setEmail(
                    student.getEmail().toLowerCase().trim()
            );

        }

        // ATTENDANCE VALIDATION

        if(student.getAttendance() != null){

            if(student.getAttendance() < 0){

                student.setAttendance(0.0);

            }

            if(student.getAttendance() > 100){

                student.setAttendance(100.0);

            }

        }

        studentRepository.save(student);

    }

    // GET ALL STUDENTS

    public List<Student> getAllStudents() {

        return studentRepository.findAll();

    }

    // DELETE STUDENT

    public void deleteStudent(Long id) {

        studentRepository.deleteById(id);

    }

    // GET STUDENT BY ID

    public Student getStudentById(Long id){

        return studentRepository.findById(id).orElse(null);

    }

}