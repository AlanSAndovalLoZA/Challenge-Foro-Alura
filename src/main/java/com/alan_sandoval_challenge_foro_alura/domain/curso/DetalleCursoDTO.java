package com.alan_sandoval_challenge_foro_alura.domain.curso;


//DTO - //Para especificar que parametros se va a mostrar el metodo
public record DetalleCursoDTO(Long id, String name, Categoria categoria, Boolean activo) {//Define los parametros a recibir

    //Constructor
    public DetalleCursoDTO(Curso curso){
        this(curso.getId(), curso.getName(), curso.getCategoria(), curso.getActivo());
    }
}


