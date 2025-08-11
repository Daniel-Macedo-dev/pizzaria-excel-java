package com.daniel.pizzaria.entities;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class Pedido {

    private int _id;
    private LocalDate _data;
    private LocalTime _hora;
    private List<ItemPedido> _itens;

    public Pedido(int id, LocalDate data, LocalTime hora, List<ItemPedido> itens) {
        _id = id;
        _data = data;
        _hora = hora;
        _itens = itens;
    }

    public int getId() {return _id;}

    public void setId(int id) {_id = id;}

    public LocalDate getData() {return _data;}

    public void setData(LocalDate data) {_data = data;}

    public LocalTime getHora() {return _hora;}

    public void setHora(LocalTime hora) {_hora = hora;}

    public List<ItemPedido> getItens() {return _itens;}

    public void setItens(List<ItemPedido> itens) {_itens = itens;}
}
