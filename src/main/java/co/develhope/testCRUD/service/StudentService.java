package co.develhope.testCRUD.service;

import co.develhope.testCRUD.entities.Student;
import co.develhope.testCRUD.repositories.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;


    public Student updateWorkingStatus(Long id, boolean isWorking) {
        Optional<Student> studentOptional = studentRepository.findById(id);
        if (studentOptional.isPresent()) {
            Student student = studentOptional.get();
            student.setWorking(isWorking);
            return studentRepository.save(student);
        } else {
            return null;
        }
    }
}

