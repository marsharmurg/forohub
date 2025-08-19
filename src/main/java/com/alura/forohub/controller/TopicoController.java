package com.aluradesafio.forohub.controller;

import com.aluradesafio.forohub.dto.DatosRegistroTopico;
import com.aluradesafio.forohub.dto.DatosListadoTopico;
import com.aluradesafio.forohub.model.Topico;
import com.aluradesafio.forohub.repository.TopicoRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository repository;

    // ✅ Registro de nuevo tópico
    @PostMapping
    public ResponseEntity<?> registrarTopico(@RequestBody @Valid DatosRegistroTopico datos) {
        boolean existe = repository.findByTituloAndMensaje(datos.getTitulo(), datos.getMensaje()).isPresent();
        if (existe) {
            return ResponseEntity.badRequest().body("Ya existe un tópico con ese título y mensaje");
        }

        Topico topico = new Topico();
        topico.setTitulo(datos.getTitulo());
        topico.setMensaje(datos.getMensaje());
        topico.setAutor(datos.getAutor());
        topico.setCurso(datos.getCurso());

        repository.save(topico);

        return ResponseEntity.ok(new DatosListadoTopico(topico));
    }

    // ✅ Listado simple de todos los tópicos
    @GetMapping
    public ResponseEntity<List<DatosListadoTopico>> listarTopicos() {
        var topicos = repository.findAll()
                .stream()
                .map(DatosListadoTopico::new)
                .toList();
        return ResponseEntity.ok(topicos);
    }

    // ✅ Detalle de un tópico por ID
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerTopicoPorId(@PathVariable Long id) {
        return repository.findById(id)
                .map(topico -> ResponseEntity.ok(new DatosListadoTopico(topico)))
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ Actualizar un tópico existente
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarTopico(
            @PathVariable Long id,
            @RequestBody @Valid DatosRegistroTopico datos) {

        return repository.findById(id).map(topico -> {
            boolean duplicado = repository.findByTituloAndMensaje(datos.getTitulo(), datos.getMensaje())
                    .filter(t -> !t.getId().equals(id))
                    .isPresent();

            if (duplicado) {
                return ResponseEntity.badRequest().body("Ya existe un tópico con ese título y mensaje");
            }

            topico.setTitulo(datos.getTitulo());
            topico.setMensaje(datos.getMensaje());
            topico.setAutor(datos.getAutor());
            topico.setCurso(datos.getCurso());

            repository.save(topico);

            return ResponseEntity.ok(new DatosListadoTopico(topico));
        }).orElse(ResponseEntity.notFound().build());
    }

    // ✅ Eliminar un tópico existente
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarTopico(@PathVariable Long id) {
        return repository.findById(id).map(topico -> {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }).orElse(ResponseEntity.notFound().build());
    }

    // ✅ Listado con paginación opcional
    @GetMapping("/paginado")
    public ResponseEntity<?> listarTopicosPaginados(
            @PageableDefault(size = 10, sort = "fechaCreacion") Pageable paginacion) {

        var page = repository.findAll(paginacion)
                .map(DatosListadoTopico::new);

        return ResponseEntity.ok(page);
    }
}
