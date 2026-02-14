package com.clinica.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.clinica.entity.Medico;
import com.clinica.repository.MedicoRepository;
import com.clinica.service.MedicoService;

@Service
public class MedicoServiceImpl implements MedicoService {

    private final MedicoRepository repo;

    // Inyección por Constructor
    public MedicoServiceImpl(MedicoRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Medico> listarTodos() {
        return repo.findAll();
    }
}