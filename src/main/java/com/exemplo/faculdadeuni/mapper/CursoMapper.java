package com.exemplo.faculdadeuni.mapper;

import com.exemplo.faculdadeuni.dto.CursoDTO;
import com.exemplo.faculdadeuni.models.Aluno;
import com.exemplo.faculdadeuni.models.Curso;

public class CursoMapper {
    public static CursoDTO toDTO(Curso curso){
        CursoDTO dto = new CursoDTO();
        dto.setId(curso.getId());
        dto.setNome(curso.getNome());
        dto.setAlunosIds(
                curso.getAlunos().stream().map(Aluno::getId).toList()
        );

    }
}
