package com.daniel.pizzaria.services;

import com.daniel.pizzaria.entities.*;
import com.daniel.pizzaria.exceptions.*;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

@Service
public class ExcelService {

    public List<Pedido> carregarPedidosDoExcel() {
        try (InputStream excelFile = getClass().getClassLoader().getResourceAsStream("dados_pizzaria.xlsx")) {

            if (excelFile == null) {
                throw new ArquivoNaoEncontradoException("Arquivo Excel não encontrado");
            }

            Workbook workbook = new XSSFWorkbook(excelFile);

            Map<String, Pizza> pizzas = carregarPizzas(workbook);
            Map<String, Pedido> pedidos = carregarPedidos(workbook);
            lerItensEPopularPedidos(workbook, pedidos, pizzas);

            return new ArrayList<>(pedidos.values());

        } catch (ArquivoNaoEncontradoException e) {
            throw e;
        } catch (Exception e) {
            throw new ErroProcessamentoException("Erro ao processar o arquivo Excel", e);
        }
    }

    private Map<String, Pizza> carregarPizzas(Workbook workbook) {
        Map<String, Pizza> pizzas = new HashMap<>();
        Sheet sheet = workbook.getSheet("Pizzas");

        for (Row row : sheet) {
            if (row.getRowNum() == 0) continue; // cabeçalho

            String pizzaId = row.getCell(0).getStringCellValue();
            String nome = row.getCell(1).getStringCellValue();
            String categoria = row.getCell(2).getStringCellValue();
            String ingredientesStr = row.getCell(3).getStringCellValue();

            List<String> ingredientes = Arrays.asList(ingredientesStr.split(","));

            pizzas.put(pizzaId, new Pizza(nome, categoria, ingredientes));
        }

        return pizzas;
    }

    private Map<String, Pedido> carregarPedidos(Workbook workbook) {
        Map<String, Pedido> pedidos = new HashMap<>();
        Sheet sheet = workbook.getSheet("Pedidos");

        for (Row row : sheet) {
            if (row.getRowNum() == 0) continue;

            String orderId = row.getCell(0).getStringCellValue();
            LocalDate data = row.getCell(1).getLocalDateTimeCellValue().toLocalDate();
            LocalTime hora = row.getCell(2).getLocalDateTimeCellValue().toLocalTime();

            pedidos.put(orderId, new Pedido(orderId.hashCode(), data, hora, new ArrayList<>()));
        }

        return pedidos;
    }

    private void lerItensEPopularPedidos(Workbook workbook, Map<String, Pedido> pedidos, Map<String, Pizza> pizzas) {
        Sheet sheet = workbook.getSheet("Detalhes do Pedido");

        for (Row row : sheet) {
            if (row.getRowNum() == 0) continue;

            String orderId = row.getCell(1).getStringCellValue();
            String pizzaId = row.getCell(2).getStringCellValue();
            int quantidade = (int) row.getCell(3).getNumericCellValue();
            double precoUnitario = row.getCell(4).getNumericCellValue();

            Pizza pizza = pizzas.get(pizzaId);
            if (pizza == null) {
                throw new FormatoInvalidoException("Pizza com ID " + pizzaId + " não encontrada.");
            }

            ItemPedido item = new ItemPedido(pizza, quantidade, precoUnitario);

            Pedido pedido = pedidos.get(orderId);
            if (pedido != null) {
                pedido.getItens().add(item);
            }
        }
    }
}
