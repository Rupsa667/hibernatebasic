package com.example.entity;


import jakarta.persistence.*;

@Entity
@Table(name="fuchka")
public class Student {
    static {
        IO.println("ENTITY STUDENT CLASS IS LOADED IN JVM MEMORY");
    }
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer rollno;
    @Column(name="mutton-roll",length=20)
    private String name;
    @Column(name="mutton-degree")
    private String degree;
    @Column(name="mutton-mobile",length=10,unique=true)
    private  Integer mobileno;

    public Student() {
        IO.println("o args cons");
    }

    public Student(Integer rollno, String name, String degree, Integer mobileno) {
        IO.println("4 args cons");
        this.rollno = rollno;
        this.name = name;
        this.degree = degree;
        this.mobileno = mobileno;
    }

    public Integer getRollno() {
        IO.println("roll getter");
        return rollno;
    }

    public void setRollno(Integer rollno) {
        IO.println("roll setter");
        this.rollno = rollno;
    }

    public String getName() {
        IO.println("name getter");
        return name;
    }

    public void setName(String name) {
        IO.println("name setter");
        this.name = name;
    }

    public String getDegree() {
        IO.println("degree getter");
        return degree;
    }

    public void setDegree(String degree) {
        IO.println("degree setter");
        this.degree = degree;
    }

    public Integer getMobileno() {
        IO.println("mobile getter");
        return mobileno;
    }

    public void setMobileno(Integer mobileno) {
        IO.println("mobile setter");
        this.mobileno = mobileno;
    }

    @Override
    public String toString() {
        return "Student{" +
                "rollno=" + rollno +
                ", name='" + name + '\'' +
                ", degree='" + degree + '\'' +
                ", mobileno=" + mobileno +
                '}';
    }
}
