package com.clinica.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.clinica.entity.Cita;
import com.clinica.service.CitaService;
import com.clinica.service.MedicoService;
import com.clinica.service.PacienteService;

@Controller
@RequestMapping("/citas")
public class CitaController {

    private final CitaService citaService;
    private final PacienteService pacienteService;
    private final MedicoService medicoService;

    // Inyección por Constructor 
    public CitaController(CitaService citaService, PacienteService pacienteService, MedicoService medicoService) {
        this.citaService = citaService;
        this.pacienteService = pacienteService;
        this.medicoService = medicoService;
    }

    // 1. Listado de citas 
    @GetMapping("/listar")
    public String listar(Model model) {
        model.addAttribute("lista", citaService.listarTodas());
        return "consultaCita"; 
    }

    // 2. Cargar datos para editar 
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") int id, Model model) {
        Cita cita = citaService.buscarPorId(id);
        model.addAttribute("cita", cita);
        model.addAttribute("pacientes", pacienteService.listarTodos());
        model.addAttribute("medicos", medicoService.listarTodos());
        return "mantenimientoCita";
    }

    // 3. Guardar cambios 
    @PostMapping("/actualizar")
    public String actualizar(@ModelAttribute Cita cita, RedirectAttributes redirect) {
        try {
            citaService.actualizar(cita);
            redirect.addFlashAttribute("mensaje", "Cita actualizada con éxito");
        } catch (Exception e) {
            redirect.addFlashAttribute("error", "Error al actualizar: " + e.getMessage());
        }
        return "redirect:/citas/listar";
    }
}