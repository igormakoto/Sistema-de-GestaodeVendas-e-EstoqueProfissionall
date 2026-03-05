package com.project.repository;

import com.project.model.Sale;
import java.io.*;
import java.util.*;

public class SaleRepository {

    private List<Sale> listaDeVendas = new ArrayList<>();


    private final String FILE_PATH = "sales.csv";


    public void registrarVenda(Sale venda) {
        this.listaDeVendas.add(venda);
        saveToFile();
    }

    // TAREFA 4.3: A ESCRITA (Programação -> Arquivo)
    public void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_PATH))) {

            for (Sale s : listaDeVendas) {
                writer.println(s.getResumo());
            }

        } catch (IOException e) {
            System.err.println("❌ Erro ao salvar: " + e.getMessage());
        }
    }

    public void loadFromFile() {
        File arquivo = new File(FILE_PATH);

        if (!arquivo.exists()) return;

        try (Scanner reader = new Scanner(arquivo)) {


            while (reader.hasNextLine()) {
                String linha = reader.nextLine();
                System.out.println("📜 Histórico carregado: " + linha);
            }

        } catch (Exception e) {
            System.err.println("❌ Erro ao carregar histórico.");
        }
    }
}