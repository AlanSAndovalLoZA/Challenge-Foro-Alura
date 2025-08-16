package com.alan_sandoval_challenge_foro_alura.domain.respuesta.validaciones.actualizar;

import com.alan_sandoval_challenge_foro_alura.domain.respuesta.ActualizarRespuestaDTO;

public interface ValidarRespuestaActualizada {

    public void validate(ActualizarRespuestaDTO data, Long respuestaId);

}
