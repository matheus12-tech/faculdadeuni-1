package com.exemplo.faculdadeuni.dto;

import java.util.List;

public class CursoDTO {
    private int id;
    private String nome;

    private List<Integer> disciplinasID;
    private List<Integer> AlunosID;


    public int getId() {return id;}
    public void setId(int id) {this.id = id;}

    public String getNome() {return nome;}
    public void setNome(String nome) {this.nome = nome;}
}
