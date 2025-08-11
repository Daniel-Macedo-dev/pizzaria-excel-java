package com.daniel.pizzaria.controller;

import com.daniel.pizzaria.entities.Pedido;
import com.daniel.pizzaria.services.ExcelService;
import com.daniel.pizzaria.services.RelatorioService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/pizzaria")
public class PizzaController {

    @Autowired
    private ExcelService excelService;

    @Autowired
    private RelatorioService relatorioService;

    @GetMapping("/pedidos")
    public List<Pedido> listarPedidos() {
        return excelService.carregarPedidosDoExcel();
    }

    @GetMapping("/relatorio/vendas-por-data")
    public Map<LocalDate, Double> vendasPorData() {
        List<Pedido> pedidos = excelService.carregarPedidosDoExcel();
        return relatorioService.totalVendidoPorData(pedidos);
    }

    @GetMapping("/relatorio/vendas-por-pizza")
    public Map<String, Integer> vendasPorPizza() {
        List<Pedido> pedidos = excelService.carregarPedidosDoExcel();
        return relatorioService.totalVendidoPorPizza(pedidos);
    }
}
