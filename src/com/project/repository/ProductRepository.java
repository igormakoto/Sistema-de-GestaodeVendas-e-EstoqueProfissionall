package com.project.repository;
import com.project.model.Product;
import java.io.*;
import java.util.*;

public class ProductRepository {
    private List<Product> listaDeProdutos;
    private final String FILE_PATH = "product.csv";

    public ProductRepository() {
        this.listaDeProdutos = new ArrayList<>();
    }

    public Product buscarNome(String nome) {
        for (Product p : listaDeProdutos) {
            if (p.getNome().equalsIgnoreCase(nome)) {
                return p;
            }
        }
        return null;
    }

    public void salvarProduto(Product product){
        listaDeProdutos.add(product);
        saveToFile();
    }

    public void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_PATH))) {
            for (Product p : listaDeProdutos) {
                writer.println(p.getNome() + ";" +
                        p.getValor() + ";" +
                        p.getQuantidade() + ";" +
                        p.getCategory());
            }
        } catch (IOException e) {
            System.err.println("❌ Erro ao salvar: " + e.getMessage());
        }
    }

    public void loadFromFile() {
        File arquivo = new File(FILE_PATH);
        if (!arquivo.exists()) return;

        try (Scanner reader = new Scanner(arquivo)) {
            listaDeProdutos.clear();
            while (reader.hasNextLine()) {
                String linha = reader.nextLine();
                String[] dados = linha.split(";");

                String nome = dados[0];
                double preco = Double.parseDouble(dados[1]);
                int qtd = Integer.parseInt(dados[2]);
                com.project.model.Category cat = com.project.model.Category.valueOf(dados[3]);

                Product p = new com.project.model.PhysicalProduct(preco, qtd, nome, cat, 0.0);
                this.listaDeProdutos.add(p);
            }
            System.out.println("📂 Estoque carregado!");
        } catch (Exception e) {
            System.err.println("❌ Erro ao carregar: " + e.getMessage());
        }
    }

    public List<Product> buscarTodos() {
        return listaDeProdutos;
    }
}