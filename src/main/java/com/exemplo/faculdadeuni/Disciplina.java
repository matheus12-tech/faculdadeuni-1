package com.exemplo.faculdadeuni;


import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Disciplina {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nome;
    private int cargaHoraria;
    @ManyToMany
    @JoinTable(name = "disciplina_professor",
    joinColumns = @JoinColumn(name = "disciplina_id"),
    inverseJoinColumns = @JoinColumn(name = "professor_id"))
    private List<Professor> professores = new ArrayList<>();

    @ManyToMany
    private List<Curso> cursos = new ArrayList<>();
}
