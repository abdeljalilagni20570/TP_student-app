/*StudentController.java*/
package com.example.student_app;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

//Définition de la classe:
@RestController
@RequestMapping("/students")
public class StudentController {


  @Autowired
  private StudentService studentService;

  //Obtenir tous les étudiants:
  @GetMapping("/")
  public List<Student> getStudents() {
    return studentService.getAllStudents();
  }

  //Obtenir l'étudiant par ID:
  @GetMapping("/{id}")
  public Student getStudent(@PathVariable Integer id) {
    return studentService.getStudentById(id);
  }

  //Créer un étudiant:
  @PostMapping("/")
  public ResponseEntity<String> postStudent(@RequestBody Student student) {
    String str = studentService.createStudent(student);
    return ResponseEntity.status(HttpStatus.CREATED).body(str);
  }

  //Mettre à jour un étudiant:
  @PutMapping("/")
  public ResponseEntity<String> putStudent(@RequestBody Student student) {
    String str = studentService.updateStudent(student);

    //Vérifier si la mise à jour a réussi
    if(str.compareTo("Student updated successfully") == 0)
       return ResponseEntity.status(HttpStatus.OK).body(str);
    else
       return ResponseEntity.status(HttpStatus.NOT_FOUND).body(str);
  }

  //Supprimer un étudiant:
  @DeleteMapping("/")
  public ResponseEntity<String> deleteStudent(@RequestParam(value = "id") int id) {
    //On appelle la méthode removeStudent de studentService pour supprimer un étudiant
    studentService.removeStudent(id);
    return ResponseEntity.status(HttpStatus.OK).body("Student deleted successfully");
  }
}
