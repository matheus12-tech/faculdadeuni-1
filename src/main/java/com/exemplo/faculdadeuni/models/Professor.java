package com.exemplo.faculdadeuni.models;


import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Professor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int matricula;
    private String nome;

    @ManyToMany(mappedBy = "professores")
    private List<Disciplina> disciplinas = new ArrayList<>();
}
