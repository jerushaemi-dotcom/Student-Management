package com.saasvaap.Student;

import jakarta.persistence.*;

@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto-increment
    public Long id;
    public String name;
    public String email;
    public int age;

    @Column(length = 10)
    public Long phoneno;
    private String gender;
    private String course;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public Long getPhoneno() { return phoneno; }
    public void setPhoneno(Long phoneno) { this.phoneno = phoneno; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }


}
