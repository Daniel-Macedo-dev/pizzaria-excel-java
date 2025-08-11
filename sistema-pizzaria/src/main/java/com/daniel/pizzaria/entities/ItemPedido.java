package com.daniel.pizzaria.entities;

public class ItemPedido {
    private Pizza _pizza;
    private int _quantidade;
    private double _precoUnitario;

    public double getTotal(){
        return _quantidade * _precoUnitario;
    }

    public ItemPedido(Pizza pizza, int quantidade, double precoUnitario) {
        _pizza = pizza;
        _quantidade = quantidade;
        _precoUnitario = precoUnitario;
    }

    public Pizza getPizza() {return _pizza;}

    public void setPizza(Pizza pizza) {_pizza = pizza;}

    public int getQuantidade() {return _quantidade;}

    public void setQuantidade(int quantidade) {_quantidade = quantidade;}

    public double getPrecoUnitario() {return _precoUnitario;}

    public void setPrecoUnitario(double precoUnitario) {_precoUnitario = precoUnitario;}
}
