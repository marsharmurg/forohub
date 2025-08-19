package com.aluradesafio.forohub.dto;

import com.aluradesafio.forohub.model.Topico;
import com.aluradesafio.forohub.model.StatusTopico;

import java.time.LocalDateTime;

public class DatosListadoTopico {

    private Long id;
    private String titulo;
    private String mensaje;
    private String autor;
    private String curso;
    private LocalDateTime fechaCreacion;
    private StatusTopico status;

    public DatosListadoTopico(Topico topico) {
        this.id = topico.getId();
        this.titulo = topico.getTitulo();
        this.mensaje = topico.getMensaje();
        this.autor = topico.getAutor();
        this.curso = topico.getCurso();
        this.fechaCreacion = topico.getFechaCreacion();
        this.status = topico.getStatus();
    }

    // Getters
    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getMensaje() { return mensaje; }
    public String getAutor() { return autor; }
    public String getCurso() { return curso; }
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public StatusTopico getStatus() { return status; }
}


