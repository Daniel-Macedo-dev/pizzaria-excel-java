# 🍕🔥 Pizzaria Excel Java 🍕🔥

Projeto em Java para gerenciar dados da pizzaria Plato’s Pizza, com base em um arquivo Excel.

## 📋 Descrição

Este projeto implementa uma API em Java que lê dados de pedidos de pizza a partir de uma planilha Excel e gera relatórios e análises. O objetivo é auxiliar a pizzaria no controle e visualização dos dados dos pedidos, integrando funcionalidades para análise de vendas.

⚠️ **ATENÇÃO:** A API está em desenvolvimento e atualmente **apenas o método GET está implementado e funcionando corretamente**. As operações de criação, atualização e exclusão (CRUD completo) ainda não foram implementadas porque o foco inicial foi garantir a correta leitura e mapeamento dos dados do Excel para os objetos Java e geração dos relatórios básicos.

## ⚙️ Tecnologias

- Java 17+
- Spring Boot
- Apache POI (para manipulação de Excel)
- Banco de dados H2 (em memória)
- Maven
- Git & GitHub

## 🗂️ Estrutura do Projeto

- `com.daniel.pizzaria`: pacote principal com a classe Main e exceptions  
- `entities`: classes que representam as entidades do sistema  
- `services`: classes para leitura do Excel e geração de relatórios  
- `resources`: arquivo Excel com dados da pizzaria  

## 🚀 Funcionalidades

- Leitura de dados de planilhas Excel  
- Mapeamento dos dados para objetos Java  
- Geração de relatórios e estatísticas  
- API REST básica para acesso aos dados (GET)  

## ▶️ Como rodar

1. Clone o repositório:

```bash
git clone https://github.com/Daniel-Macedo-dev/pizzaria-excel-java.git
```

2. Abra o projeto em sua IDE favorita (IntelliJ IDEA, Eclipse).  
3. Configure a JDK 17 ou superior.  
4. Execute a classe Main para carregar os dados e gerar relatórios.

---

Qualquer dúvida ou sugestão, fique à vontade para abrir uma issue ou pull request.  
Obrigado por conferir o projeto! 🍕😄
