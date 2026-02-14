package com.clinica.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "medico")
public class Medico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_medico;
    private String nombres;
    private String especialidad;

    public Medico() {}

    // Getters y Setters
    public int getId_medico() { return id_medico; }
    public void setId_medico(int id_medico) { this.id_medico = id_medico; }
    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }
    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }
}