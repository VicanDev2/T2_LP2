package com.clinica.service;
import java.util.List;
import com.clinica.entity.Cita;

public interface CitaService {
    List<Cita> listarTodas();
    Cita buscarPorId(int id);
    void actualizar(Cita cita);
}