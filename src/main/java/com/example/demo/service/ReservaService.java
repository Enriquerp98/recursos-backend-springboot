package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Reserva;
import com.example.demo.exception.ReservaNoDisponibleException;
import com.example.demo.model.EstadoReserva;
import com.example.demo.model.Recurso;
import com.example.demo.model.Usuario;
import com.example.demo.repository.ReservaRepository;

@Service
public class ReservaService {

    private final ReservaRepository repo;

    public ReservaService(ReservaRepository repo) {
        this.repo = repo;
    }

    public Reserva crear(Usuario usuario, Recurso recurso, LocalDateTime inicio, LocalDateTime fin) {

        if (usuario == null || recurso == null) {
            throw new IllegalArgumentException("Usuario o recurso no existen");
        }

        if (inicio == null || fin == null) {
            throw new IllegalArgumentException("Las fechas de inicio y fin son obligatorias");
        }

        if (!inicio.isBefore(fin)) {
            throw new IllegalArgumentException("La fecha de inicio debe ser anterior a la de fin");
        }

        // 1) Buscar reservas solapadas ACTIVA para ese recurso
        List<Reserva> solapadas =
                repo.findByRecursoIdAndEstadoAndInicioLessThanAndFinGreaterThan(
                        recurso.getId(),
                        EstadoReserva.ACTIVA,
                        fin,
                        inicio
                );

        if (!solapadas.isEmpty()) {
            throw new ReservaNoDisponibleException("El recurso ya está reservado en ese intervalo");
        }

        // 2) Crear y guardar
        Reserva r = new Reserva(usuario, recurso, inicio, fin);
        return repo.save(r);
    }

    public List<Reserva> listar() {
        return repo.findAll();
    }

    public Reserva buscar(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void cancelar(Long id) {
        Reserva r = buscar(id);
        if (r != null) {
            r.setEstado(EstadoReserva.CANCELADA);
            repo.save(r);
        }
    }

}
