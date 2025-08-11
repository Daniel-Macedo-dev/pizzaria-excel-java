package com.daniel.pizzaria.entities;
import java.util.List;

public class Pizza {

    private String _nome;
    private String _categoria;
    private List<String> _ingredientes;

    public Pizza(String nome, String categoria, List<String> ingredientes) {
        _nome = nome;
        _categoria = categoria;
        _ingredientes = ingredientes;
    }

    public String getNome() {return _nome;}

    public void setNome(String nome) {_nome = nome;}

    public String getCategoria() {return _categoria;}

    public void setCategoria(String categoria) {_categoria = categoria;}

    public List<String> get_ingredientes() {return _ingredientes;}

    public void set_ingredientes(List<String> ingredientes) {_ingredientes = ingredientes;}
}
