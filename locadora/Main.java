import java.util.Scanner;

import view.ViewCliente;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        // MENU PRINCIPAL

        Scanner sc = new Scanner(System.in);
        int op;

        do {
            // execução de instruções enquanto o while não for verdadeiro
            // MENU PRINCIPAL

            // Menu principal
            System.out.println("===================================");
            System.out.println("      LOCADORA - IFSP CAMPINAS     ");
            System.out.println("===================================");
            System.out.println(" Escolha qual parte do sistema deseja acessar: ");
            System.out.println(" [1] Cliente");
            System.out.println(" [2] Funcionário (em manutenção)");
            System.out.println(" [3] Veículos (em manutenção)");
            System.out.println(" [4] Combustível (em manutenção)");
            System.out.println(" [5] Categoria (em manutenção)");
            System.out.println(" [6] Ordem de Serviço (em manutenção)");
            System.out.println(" [0] Sair");
            System.out.println("===================================");

            System.out.print("Digite sua opção: ");
            op = sc.nextInt();

            // Simulação de carregamento
            System.out.println("\n-----------------------------------");
            System.out.println("Opção escolhida: " + op);

            // Simulação de carregamento
            System.out.print("Carregando");
            for (int i = 0; i < 5; i++) {
                Thread.sleep(250);
                System.out.print(".");
            }
            System.out.println("\n-----------------------------------");
            System.out.println("Sistema carregado com sucesso!\n");

            switch (op) {
                case 1: // SUBMENU DO CLIENTE
                    ViewCliente.menuCliente(sc); //FUNÇÃO DO MENU DO CLIENTE
                    break;

                case 2: //FUNCIONARIO

                    break;

                default: System.out.println("Opção inválida! Tente novamente.");
                    break;
            }

        } while (op != 0);
    }
}