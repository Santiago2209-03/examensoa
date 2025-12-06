package com.example.demo.soap;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "getStudentResponse", namespace = "http://example.com/demo/soap")
@XmlAccessorType(XmlAccessType.FIELD)
public class GetStudentResponse {

    @XmlElement(name = "id", namespace = "http://example.com/demo/soap")
    private int id;

    @XmlElement(name = "name", namespace = "http://example.com/demo/soap")
    private String name;

    @XmlElement(name = "grade", namespace = "http://example.com/demo/soap")
    private double grade;

    @XmlElement(name = "matricula", namespace = "http://example.com/demo/soap")
    private String matricula;

    @XmlElement(name = "curso", namespace = "http://example.com/demo/soap")
    private String curso;

    @XmlElement(name = "email", namespace = "http://example.com/demo/soap")
    private String email;

    @XmlElement(name = "telefono", namespace = "http://example.com/demo/soap")
    private String telefono;

    public GetStudentResponse() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}
