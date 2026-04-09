package com.klu.entity;



import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "students")
@Schema(description = "Student entity representing student details")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Unique ID of the student", example = "1")
    private Long id;

    @NotBlank(message = "Name is required")
    @Schema(description = "Name of the student", example = "Sravya")
    private String name;

    @Email(message = "Enter valid email")
    @NotBlank(message = "Email is required")
    @Schema(description = "Email of the student", example = "sravya@gmail.com")
    private String email;

    @NotBlank(message = "Course is required")
    @Schema(description = "Course of the student", example = "B.Tech")
    private String course;

    public Student() {
    }

    public Student(Long id, String name, String email, String course) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }
}
