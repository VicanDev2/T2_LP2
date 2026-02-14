package com.clinica.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.clinica.entity.Cita;
import com.clinica.repository.CitaRepository;
import com.clinica.service.CitaService;

@Service
public class CitaServiceImpl implements CitaService {

    private final CitaRepository repo; 

    // Constructor para Inyección de Dependencias
    public CitaServiceImpl(CitaRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Cita> listarTodas() {
        return repo.findAll();
    }

    @Override
    public Cita buscarPorId(int id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void actualizar(Cita cita) {
        repo.save(cita);
    }
}