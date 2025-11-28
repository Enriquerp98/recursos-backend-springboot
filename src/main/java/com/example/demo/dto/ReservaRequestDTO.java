package com.example.demo.dto;

public class ReservaRequestDTO {

    private Long idUsuario;
    private Long idRecurso;
    private String inicio;
    private String fin;

    public ReservaRequestDTO() {
    }

    public Long getIdUsuario() { return idUsuario; }
    public Long getIdRecurso() { return idRecurso; }
    public String getInicio() { return inicio; }
    public String getFin() { return fin; }

    public void setIdUsuario(Long idUsuario) { this.idUsuario = idUsuario; }
    public void setIdRecurso(Long idRecurso) { this.idRecurso = idRecurso; }
    public void setInicio(String inicio) { this.inicio = inicio; }
    public void setFin(String fin) { this.fin = fin; }
}
