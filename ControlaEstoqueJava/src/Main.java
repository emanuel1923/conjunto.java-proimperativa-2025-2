import java.util.Scanner;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ControleEstoque sistema = new ControleEstoque();
        int opcao;

        sistema.adicionarProduto(new Produto("Monitor 24p", 15, 850.00, "Fornecedor A", "Eletronicos", 5));
        sistema.adicionarProduto(new Produto("Teclado Mec.", 8, 300.00, "Fornecedor B", "Perifericos", 10));
        sistema.adicionarProduto(new Produto("Mouse Pad XL", 25, 50.00, "Fornecedor A", "Acessorios", 30));
        sistema.adicionarProduto(new Produto("Headset Pro", 2, 450.00, "Fornecedor C", "Perifericos", 5));

        do {
            System.out.println("\n=============================================");
            System.out.println("           CONTROLE DE ESTOQUE V1.0");
            System.out.println("=============================================");
            System.out.println("1. Entrada de Produto (Compra/Devolução)");
            System.out.println("2. Baixa de Produto (Venda)");
            System.out.println("3. Exibir Estoque Atual");
            System.out.println("4. Verificar Estoque Mínimo (Alerta)");
            System.out.println("5. Filtrar por Fornecedor");
            System.out.println("6. Filtrar por Categoria");
            System.out.println("7. Calcular Valor Total (OTB Simplificado)");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
                scanner.nextLine();

                switch (opcao) {
                    case 1:
                        System.out.print("Nome do produto para entrada: ");
                        String nomeEntrada = scanner.nextLine();
                        System.out.print("Quantidade a adicionar: ");
                        int qtdeEntrada = scanner.nextInt();
                        scanner.nextLine();
                        sistema.realizarEntrada(nomeEntrada, qtdeEntrada);
                        break;

                    case 2:
                        System.out.print("Nome do produto para baixa: ");
                        String nomeSaida = scanner.nextLine();
                        System.out.print("Quantidade a dar baixa: ");
                        int qtdeSaida = scanner.nextInt();
                        scanner.nextLine();
                        sistema.realizarSaida(nomeSaida, qtdeSaida);
                        break;

                    case 3:
                        sistema.exibirEstoqueAtual();
                        break;

                    case 4:
                        sistema.verificarEstoqueMinimo();
                        break;

                    case 5:
                        System.out.print("Nome do Fornecedor para filtrar: ");
                        String fornecedorFiltro = scanner.nextLine();
                        List<Produto> filtradosF = sistema.filtrarPorFornecedor(fornecedorFiltro);
                        sistema.exibirEstoqueAtual(filtradosF);
                        break;

                    case 6:
                        System.out.print("Nome da Categoria para filtrar: ");
                        String categoriaFiltro = scanner.nextLine();
                        List<Produto> filtradosC = sistema.filtrarPorCategoria(categoriaFiltro);
                        sistema.exibirEstoqueAtual(filtradosC);
                        break;
                        
                    case 7:
                        System.out.print("Categoria para calcular valor total: ");
                        String categoriaOTB = scanner.nextLine();
                        double total = sistema.calcularOTBPorCategoria(categoriaOTB);
                        System.out.printf("💰 Valor total do estoque na categoria '%s': R$ %.2f\n", categoriaOTB, total);
                        break;

                    case 0:
                        System.out.println("Programa encerrado. Até mais!");
                        break;

                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                        break;
                }
            } else {
                System.out.println("Entrada inválida. Por favor, digite um número.");
                scanner.nextLine();
                opcao = -1;
            }

        } while (opcao != 0);

        scanner.close();
    }
}