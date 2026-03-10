package com.alura.forohub.domain.topico;

import com.alura.forohub.domain.respuesta.DatosDetalleRespuesta;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public record DatosDetalleTopico(
        Long id,
        String titulo,
        String mensaje,
        LocalDateTime fechaCreacion,
        String status,
        String autor,
        String curso,
        List<DatosDetalleRespuesta> respuestas
) {
    public DatosDetalleTopico(Topico topico) {
        this(topico.getId(), topico.getTitulo(), topico.getMensaje(), topico.getFechaCreacion(), 
             topico.getStatus(), topico.getAutor(), topico.getCurso(),
             topico.getRespuestas().stream().map(DatosDetalleRespuesta::new).collect(Collectors.toList()));
    }
}
