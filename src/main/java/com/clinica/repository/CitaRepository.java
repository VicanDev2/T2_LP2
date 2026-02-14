package com.clinica.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.clinica.entity.Cita;
public interface CitaRepository extends JpaRepository<Cita, Integer> {}