package CarrinhoDeCompras;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Endereco endereco;
        Scanner scanner = new Scanner(System.in);
        // Criação do carrinhoo
        System.out.println("Vamos criar o seu carrinho!");
        System.out.println("Digite o nome do carrinho (ex: Compras do Mês): ");
        String nome = scanner.nextLine();
        System.out.println("Digite a descrição do carinho: ");
        String descricao = scanner.nextLine();
        System.out.println("Qual o seu nome?");
        String nomePessoa = scanner.nextLine();

        System.out.println("Qual data de inicio do seu carrinho: ?");
        String data = scanner.nextLine();

        System.out.println("Ótimo! "+nomePessoa + " Vamos agora criar seu carrinho: ");
        // Objeto Carrinho criado fora do loop

        Carrinho carrinho = new Carrinho(nome, descricao);
        System.out.println("Carrinho '" + carrinho.getNome() + "' criado com sucesso!\n");

        int opcao = -1; // Inicia com um valor qualquer

        // loop do MENU PRINCIPAL
        do {
            System.out.println("--- MENU ---");
            System.out.println("1 - Adicionar itens");
            System.out.println("3 - Ver carrinho");
            System.out.println("0 - Sair do programa");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine(); // <-- IMPORTANTE: Consome o "Enter" que sobrou do nextInt()

            // 3. Estrutura de decisão (if/else if)
            if (opcao == 1) {
                //  Inicia a ESTRUTURA DE REPETIÇÃO para ADICIONAR ITENS

                System.out.println("\n--- Adicionando Itens ---");
                while (true) {
                    System.out.print("Digite o nome do item (ou '2' para parar): ");
                    String item = scanner.nextLine(); // Lê o nome do item

                    if (item.equals("2")) {
                        System.out.println("Voltando ao menu principal...\n");
                        break;
                    } else {
                        // Adiciona o item digitado ao carrinho
                        carrinho.addItemCarrinho(item);
                    }
                }
                //  Fim da estrutura de adicionar itens

            } else if (opcao == 3) {
                // Mostra a lista
                carrinho.verCarrinho();

            } else if (opcao == 0) {
                // --- Encerra o programa ---
                System.out.println("Carrinho Fechado!");

            } else {
                System.out.println("Opção inválida! Tente novamente.");
            }

        } while (opcao != 0);

        System.out.println("Carrinho finalizado! " + nomePessoa + " Agora, digite seu endereco: ");
        System.out.println("Digite sua rua: ");
        String rua = scanner.nextLine();
        System.out.println("Digite sua cep: ");
        String cep = scanner.nextLine();
        System.out.println("Digite seu numero: ");
        int numero = scanner.nextInt();
        System.out.println("Digite um complemento:");
        String complemento = scanner.nextLine();

        Endereco endereco1 = new  Endereco(rua, cep, numero, complemento);
        System.out.println("Endereço: ");
        endereco1.verEndereco();
        Data dataGeral = new Data(data);
        dataGeral.verDataInicio();

        System.out.println("Como Deseja ver o formato da data? \n [ 1 ] Brasil ," +
                "[ 2 ] EUA ou [ 0 ] Para Finalizar o Programa");
        String opData = scanner.next();
        if (opData.equals("1")) {
            System.out.println("Data Brasil: " + dataGeral.getFormatoBrasil());
        } else if (opData.equals("2")) {
            System.out.println("Data EUA: " + dataGeral.getFormatoEua());
        } else if  (opData.equals("0")) {
            System.out.println("Programa finalizado!");
        }
        scanner.close();
    }
}