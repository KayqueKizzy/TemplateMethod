package main;

import model.ProcessadorClientes;
import model.ProcessadorProdutos;
import model.ProcessadorVendas;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== PROCESSAMENTO DE CLIENTES ===");
        ProcessadorClientes clientes = new ProcessadorClientes();
        clientes.processarArquivo();

        System.out.println("\n=== PROCESSAMENTO DE PRODUTOS ===");
        ProcessadorProdutos produtos = new ProcessadorProdutos();
        produtos.processarArquivo();

        System.out.println("\n=== PROCESSAMENTO DE VENDAS ===");
        ProcessadorVendas vendas = new ProcessadorVendas();
        vendas.processarArquivo();
    }
}