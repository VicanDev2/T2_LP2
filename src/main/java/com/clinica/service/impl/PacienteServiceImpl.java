package com.clinica.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.clinica.entity.Paciente;
import com.clinica.repository.PacienteRepository;
import com.clinica.service.PacienteService;

@Service
public class PacienteServiceImpl implements PacienteService {

    
    private final PacienteRepository repo;

   
    public PacienteServiceImpl(PacienteRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Paciente> listarTodos() {
        return repo.findAll();
    }
}