package com.project.product.service;
import com.project.model.Product;
import com.project.model.Sale;
import com.project.repository.ProductRepository;
import com.project.repository.SaleRepository;
public class InventoryService {
    private ProductRepository productRepo;
    private SaleRepository saleRepo;

    public InventoryService(ProductRepository productRepo, SaleRepository saleRepo){
    this.productRepo=productRepo;
    this.saleRepo=saleRepo;
    }
    public void sellProduct(String nomeBusca, int qtdDesejada) {
        try {
            Product p = productRepo.buscarNome(nomeBusca);

            if (p == null) {
                throw new Exception("Produto não encontrado!");
            }

            if (p.getQuantidade() < qtdDesejada) {
                throw new Exception("Estoque insuficiente! Temos apenas: " + p.getQuantidade());
            }
            p.reduzirEstoque(qtdDesejada);
             Sale novaVenda = new Sale(p, qtdDesejada);

            saleRepo.registrarVenda(novaVenda);

            System.out.println("✅ Venda concluída: " + p.getNome());
        } catch (Exception e) {
            System.err.println("❌ Erro: " + e.getMessage());
        }
    }
    public void addProduct(Product p) {
        productRepo.salvarProduto(p);
    }
}
