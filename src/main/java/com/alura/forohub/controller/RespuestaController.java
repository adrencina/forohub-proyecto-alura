package com.alura.forohub.controller;

import com.alura.forohub.domain.respuesta.DatosRegistroRespuesta;
import com.alura.forohub.domain.respuesta.Respuesta;
import com.alura.forohub.domain.respuesta.RespuestaRepository;
import com.alura.forohub.domain.topico.TopicoRepository;
import com.alura.forohub.domain.usuario.UsuarioRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/respuestas")
public class RespuestaController {

    @Autowired
    private RespuestaRepository repository;

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @PostMapping
    @Transactional
    public ResponseEntity registrar(@RequestBody @Valid DatosRegistroRespuesta datos) {
        var topico = topicoRepository.findById(datos.topicoId()).orElseThrow(() -> new RuntimeException("Tópico no encontrado"));
        var autor = usuarioRepository.findById(datos.autorId()).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        
        var respuesta = new Respuesta(datos, topico, (com.alura.forohub.domain.usuario.Usuario) autor);
        repository.save(respuesta);

        return ResponseEntity.ok("Respuesta registrada con éxito!");
    }
}
