package com.clinica.entity;

import jakarta.persistence.*;
import java.time.LocalDate; 
import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Table(name = "cita")
public class Cita {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id_cita;
	
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate fecha;
	
	private double costo;

	@ManyToOne
	@JoinColumn(name = "id_paciente")
	private Paciente paciente;


	@ManyToOne
	@JoinColumn(name = "id_medico")
	private Medico medico;

	// Constructor vacío
	public Cita() {}

	// --- GETTERS Y SETTERS ---
	public int getId_cita() { return id_cita; }
	public void setId_cita(int id_cita) { this.id_cita = id_cita; }

	public LocalDate getFecha() { return fecha; }
	public void setFecha(LocalDate fecha) { this.fecha = fecha; }

	public double getCosto() { return costo; }
	public void setCosto(double costo) { this.costo = costo; }

	public Paciente getPaciente() { return paciente; }
	public void setPaciente(Paciente paciente) { this.paciente = paciente; }

	public Medico getMedico() { return medico; }
	public void setMedico(Medico medico) { this.medico = medico; }
}