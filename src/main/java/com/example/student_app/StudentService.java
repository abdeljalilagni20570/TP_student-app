package com.example.student_app;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
  @Autowired
  StudentRepository studentRepository;

  //Récupérer la liste 
  public List<Student> getAllStudents() {
    return studentRepository.findAll();
  }

  //Récupérer un étudiant 
  public Student getStudentById(int id) {
    return studentRepository.findById(id).get();
  }

  //Ajouter un nouvel étudiant.
  public String createStudent(Student student) {
    studentRepository.save(student);
    return "Student added successfully";
  }

  //Supprimer un étudiant 
  public void removeStudent(int id) {
    studentRepository.deleteById(id);
  }

  //Modifier un étudiant existant dans le studentModel.
  public String updateStudent(Student student) {
    Optional<Student> studentOptional = studentRepository.findById(student.getId());
    if (studentOptional.isPresent()) {
      studentRepository.save(student);
      return "Student updated successfully";
    }
    return "Student not found";
  }
}
