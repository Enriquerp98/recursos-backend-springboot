package com.example.demo.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Reserva;
import com.example.demo.model.Recurso;
import com.example.demo.model.Usuario;
import com.example.demo.service.RecursoService;
import com.example.demo.service.ReservaService;
import com.example.demo.service.UsuarioService;
import com.example.demo.dto.ReservaRequestDTO;

@RestController
@RequestMapping("/api/reservas")
public class ReservaController {

    private final ReservaService reservas;
    private final UsuarioService usuarios;
    private final RecursoService recursos;

    public ReservaController(ReservaService reservas, UsuarioService usuarios, RecursoService recursos) {
        this.reservas = reservas;
        this.usuarios = usuarios;
        this.recursos = recursos;
    }

    @GetMapping
    public List<Reserva> listar() {
        return reservas.listar();
    }

    @PostMapping
    public ResponseEntity<Reserva> crear(@RequestBody ReservaRequestDTO dto) {

        Usuario u = usuarios.buscarPorId(dto.getIdUsuario());
        Recurso r = recursos.buscarPorId(dto.getIdRecurso());

        if (u == null || r == null) {
            return ResponseEntity.badRequest().build();
        }

        Reserva creada = reservas.crear(
                u,
                r,
                LocalDateTime.parse(dto.getInicio()),
                LocalDateTime.parse(dto.getFin())
        );

        return ResponseEntity.ok(creada);
    }
}
