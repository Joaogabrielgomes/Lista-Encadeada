import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ListaEncadeada<Integer> lista = new ListaEncadeada<>();
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=== MENU LISTA ENCADEADA ===");
            System.out.println("1 - Adicionar no fim");
            System.out.println("2 - Adicionar em posição específica");
            System.out.println("3 - Buscar elemento");
            System.out.println("4 - Remover primeiro elemento");
            System.out.println("5 - Remover último elemento");
            System.out.println("6 - Remover em posição específica");
            System.out.println("7 - Exibir lista");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o elemento: ");
                    int elem1 = sc.nextInt();
                    lista.adicionar(elem1);
                    System.out.println("Elemento " + elem1 + " adicionado no fim.");
                    lista.exibir();
                    break;

                case 2:
                    System.out.print("Digite a posição: ");
                    int pos = sc.nextInt();
                    System.out.print("Digite o elemento: ");
                    int elem2 = sc.nextInt();
                    try {
                        lista.adicionar(pos, elem2);
                        System.out.println("Elemento " + elem2 + " adicionado na posição " + pos + ".");
                    } catch (Exception e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    lista.exibir();
                    break;

                case 3:
                    System.out.print("Digite a posição para buscar: ");
                    int posBusca = sc.nextInt();
                    try {
                        System.out.println("Elemento encontrado: " + lista.buscar(posBusca));
                    } catch (Exception e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    lista.exibir();
                    break;

                case 4:
                    try {
                        lista.removerInicio();
                        System.out.println("Primeiro elemento removido.");
                    } catch (Exception e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    lista.exibir();
                    break;

                case 5:
                    try {
                        lista.removerFim();
                        System.out.println("Último elemento removido.");
                    } catch (Exception e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    lista.exibir();
                    break;

                case 6:
                    System.out.print("Digite a posição para remover: ");
                    int posRemover = sc.nextInt();
                    try {
                        lista.remover(posRemover);
                        System.out.println("Elemento da posição " + posRemover + " removido.");
                    } catch (Exception e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    lista.exibir();
                    break;

                case 7:
                    System.out.println("Elementos da lista:");
                    lista.exibir();
                    break;

                case 0:
                    System.out.println("Saindo do programa...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        sc.close();
    }
}
