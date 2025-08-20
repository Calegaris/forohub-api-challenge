package com.alura.forohub.topico.controlador;

import com.alura.forohub.topico.dto.DatosActualizarTopicoDTO;
import com.alura.forohub.topico.dto.DatosRegistroTopicoDTO;
import com.alura.forohub.topico.dto.DatosRespuestaTopicoDTO;
import com.alura.forohub.topico.entidad.Topico;
import com.alura.forohub.topico.repositorio.TopicoRepository;
import com.alura.forohub.curso.repositorio.CursoRepository;
import com.alura.forohub.usuario.repositorio.UsuarioRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private CursoRepository cursoRepository;

    @PostMapping
    @Transactional
    public ResponseEntity registrar(@RequestBody @Valid DatosRegistroTopicoDTO datos) {
        // Verificar si el tópico ya existe
        if (topicoRepository.existsByTituloAndMensaje(datos.titulo(), datos.mensaje())) {
            return ResponseEntity.badRequest().body("El tópico ya existe con el mismo título y mensaje.");
        }

        // Obtener el autor y el curso de la base de datos
        var autor = usuarioRepository.findById(datos.autorId()).orElseThrow(() -> new IllegalArgumentException("Autor no encontrado"));
        var curso = cursoRepository.findById(datos.cursoId()).orElseThrow(() -> new IllegalArgumentException("Curso no encontrado"));

        // Crear y guardar el tópico
        var topico = new Topico(null, datos.titulo(), datos.mensaje(), LocalDateTime.now(), "OPEN", autor, curso);
        topicoRepository.save(topico);

        return ResponseEntity.ok("Tópico registrado con éxito.");
    }

    @GetMapping
    public ResponseEntity<Page<DatosRespuestaTopicoDTO>> listarTopicos(
            @PageableDefault(sort = "fechaCreacion", direction = Sort.Direction.ASC, size = 10) Pageable paginacion
    ) {
        var page = topicoRepository.findAll(paginacion).map(DatosRespuestaTopicoDTO::new);
        return ResponseEntity.ok(page);
    }



    @GetMapping("/{id}")
    public ResponseEntity<DatosRespuestaTopicoDTO> detalleTopico(@PathVariable Long id) {
        var topico = topicoRepository.findById(id).orElse(null);

        if (topico == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(new DatosRespuestaTopicoDTO(topico));
    }

    @PutMapping
    @Transactional
    public ResponseEntity actualizarTopico(@RequestBody @Valid DatosActualizarTopicoDTO datos) {
        // Buscar el tópico por ID
        var topicoOptional = topicoRepository.findById(datos.id());

        // Verificar si el tópico existe
        if (topicoOptional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        // Obtener el tópico y actualizar sus datos
        var topico = topicoOptional.get();
        topico.actualizarDatos(datos);

        // Devolver la respuesta
        return ResponseEntity.ok(new DatosRespuestaTopicoDTO(topico));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity eliminarTopico(@PathVariable Long id) {
        // Verificar si el tópico existe
        if (topicoRepository.existsById(id)) {
            topicoRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }

        // Si no existe, devolver 404 Not Found
        return ResponseEntity.notFound().build();
    }







}