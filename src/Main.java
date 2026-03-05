
import com.project.model.*;
import com.project.repository.*;
import com.project.product.service.InventoryService;
import java.util.Scanner;
import java.util.List;
public class Main {
    public static void main(String[] args) {
        ProductRepository p = new ProductRepository();
        SaleRepository sale = new SaleRepository();
        InventoryService service = new InventoryService(p, sale);

        p.loadFromFile();
        sale.loadFromFile();

    Scanner scanner = new Scanner(System.in);
    boolean rodando = true;
        System.out.println("---BEM VINDO---");
        while (rodando){
            System.out.println("\n 1. Cadastrar Produto | 2. Vender | 3. Ver Estoque | 0. Sair");
            int opcao = scanner.nextInt();
            scanner.nextLine();
            switch (opcao){
                case 1:
                    System.out.println("Digite o nome do produto: ");
                    String nome = scanner.nextLine();
                    System.out.println("Digite o preço: ");
                    double preco = scanner.nextDouble();
                    System.out.println("Digite a quantidade: ");
                    int quantidade = scanner.nextInt();

                    scanner.nextLine();
                    System.out.println("Digite a categoria(Eletrônicos, Roupas, Comidas, Livros, Outros...): ");
                    String categoriaDigitada = scanner.nextLine().toUpperCase();
                    try {
                        Category category = Category.valueOf(categoriaDigitada);

                        System.out.print("Digite o peso: ");
                        double peso = scanner.nextDouble();
                        scanner.nextLine();

                        Product produtoNovo = new PhysicalProduct(preco, quantidade, nome, category, peso);
                        service.addProduct(produtoNovo);
                        System.out.println("✅ Produto cadastrado com sucesso!");

                    } catch (IllegalArgumentException e) {
                        System.out.println("❌ ERRO: Categoria '" + categoriaDigitada + "' não existe!");
                        System.out.println("Certifique-se de digitar exatamente como na lista.");

                    }
                    break;
                case 2:
                    System.out.println("---ÁREA DE VENDA---");
                    System.out.println("Digite o produto: ");
                    String nomeDaVenda = scanner.nextLine();
                    System.out.println("Digite a quantidade: ");
                    int quantidadeDaVenda = scanner.nextInt();
                    service.sellProduct(nomeDaVenda, quantidadeDaVenda);
                case 3:
                    System.out.println("\n--- ESTOQUE ATUAL ---");

                    List<Product> listaParaExibir = p.buscarTodos();

                    if (listaParaExibir.isEmpty()) {
                        System.out.println("O estoque está vazio.");
                    } else {
                        for (Product prod : listaParaExibir) {
                            System.out.println("Nome: " + prod.getNome() +
                                    " | Preço: R$ " + prod.getValor() +
                                    " | Qtd: " + prod.getQuantidade());
                        }
                    }
                    break;
                case 0:
                    System.out.println("SAINDO...");
                    rodando = false;
                    break;
        }
    }
    }
}