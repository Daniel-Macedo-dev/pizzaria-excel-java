package com.daniel.pizzaria.services;

import com.daniel.pizzaria.entities.Pedido;
import com.daniel.pizzaria.entities.ItemPedido;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class RelatorioService {

    public Map<LocalDate, Double> totalVendidoPorData(List<Pedido> pedidos) {
        return pedidos.stream()
                .collect(Collectors.groupingBy(
                        Pedido::getData,
                        Collectors.summingDouble(pedido -> pedido.getItens().stream()
                                .mapToDouble(ItemPedido::getTotal)
                                .sum())
                ));
    }

    public Map<String, Integer> totalVendidoPorPizza(List<Pedido> pedidos) {
        Map<String, Integer> totalPorPizza = new HashMap<>();

        for (Pedido pedido : pedidos) {
            for (ItemPedido item : pedido.getItens()) {
                String nome = item.getPizza().getNome();
                int quantidade = item.getQuantidade();
                totalPorPizza.put(nome, totalPorPizza.getOrDefault(nome, 0) + quantidade);
            }
        }
        return totalPorPizza;
    }
}
