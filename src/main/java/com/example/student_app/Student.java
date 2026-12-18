package com.example.student_app;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

//Définition de la classe:
@Entity
public class Student {

  // Les attributs:
  @Id
  private Integer id; //L'identifiant unique de l'étudiant.
  private String firstName; // Le prénom de l'étudiant.
  private String secondName; // Le nom de famille de l'étudiant.
  private String phone; // Le numéro de téléphone de l'étudiant.
  private String email; // L'adresse e-mail de l'étudiant.

  // Constructeur paramétré:
  public Student(Integer id, String firstName, String secondName, String phone, String email) {
    this.id = id;
    this.firstName = firstName;
    this.secondName = secondName;
    this.phone = phone;
    this.email = email;
  }

  // Constructeur sans paramètres:
  public Student() {
  }

  // les getters et les setters :
  public Integer getId() {
    return id;
  }
  public void setId(Integer id) {
    this.id = id;
  }
  public String getFirstName() {
    return firstName;
  }
  public void setFirstName(String firstName) {
    this.firstName = firstName;
  }
  public String getSecondName() {
    return secondName;
  }
  public void setSecondName(String secondName) {
    this.secondName = secondName;
  }
  public String getPhone() {
    return phone;
  }
  public void setPhone(String phone) {
    this.phone = phone;
  }
  public String getEmail() {
    return email;
  }
  public void setEmail(String email) {
    this.email = email;
  }

  //Méthode toString
  @Override
  public String toString() {
    return "Student [id=" + id + ", firstName=" + firstName + ", secondName=" + secondName +
    ", phone=" + phone + ", email=" + email + "]";
  }
}
