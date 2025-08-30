package view;

import controller.CRUDCliente;
import java.util.Scanner;
import model.Cliente;

public class ViewCliente {
    // SUBMENU DO CLIENTE
    public static void menuCliente(Scanner sc) {
        int opCliente;
        
        // estrutura para menu interativo

        CRUDCliente crudCliente = new CRUDCliente(); //Instancia Unica para todas as operações

        do {
            System.out.println("===================================");
            System.out.println("           ÁREA DO CLIENTE         ");
            System.out.println("===================================");
            System.out.println(" [1] Cadastrar Cliente");
            System.out.println(" [2] Editar Cliente");
            System.out.println(" [3] Mostrar Cliente");
            System.out.println(" [4] Excluir Cliente");
            System.out.println(" [5] Listar Todos os Clientes");
            System.out.println(" [0] Voltar ao menu principal");

            System.out.print("Digite sua opção: ");
            opCliente = sc.nextInt();

            sc.nextLine(); // consumir quebra de linha

            switch (opCliente) {
                case 1 -> { // CADASTRAR
                    System.out.println(">>> Cadastrando cliente...");
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("CPF: ");
                    String cpf = sc.nextLine();
                    System.out.print("Telefone: ");
                    String telefone = sc.nextLine();
                    System.out.print("Endereço: ");
                    String endereco = sc.nextLine();
                    System.out.print("CNH: ");
                    String cnh = sc.nextLine();
                    System.out.print("Tipo CNH: ");
                    String tipoCNH = sc.nextLine();
                    System.out.print("Data de Nascimento: ");
                    String dataNasc = sc.nextLine();

                    Cliente c = new Cliente(nome, cpf, telefone, endereco, cnh, tipoCNH, dataNasc);
                    crudCliente.salvar(c);
                }

                case 2 -> { // EDITAR

                    System.out.println(">>> Editando cliente...");
                    System.out.print("Informe o CPF do cliente que deseja editar: ");
                    String cpfEditar = sc.nextLine();

                    // Buscar o cliente atual
                    Cliente clienteAtual = crudCliente.buscarPorCpf(cpfEditar);
                    if (clienteAtual == null) {
                        System.out.println(">>> Cliente não encontrado!");
                        continue;
                    }

                    // Mostrar dados atuais
                    System.out.println("\nDados atuais do cliente:");
                    System.out.println("Nome: " + clienteAtual.getNome());
                    System.out.println("CPF: " + clienteAtual.getCpf());
                    System.out.println("Telefone: " + clienteAtual.getTelefone());
                    System.out.println("Endereço: " + clienteAtual.getEndereco());
                    System.out.println("CNH: " + clienteAtual.getCNH());
                    System.out.println("Tipo CNH: " + clienteAtual.getTipoCNH());
                    System.out.println("Data de Nascimento: " + clienteAtual.getDataNascimento());

                    System.out.println("\nDigite os novos dados (pressione Enter para manter o valor atual):");

                    System.out.print("Novo nome [" + clienteAtual.getNome() + "]: ");
                    String novoNome = sc.nextLine();
                    if (novoNome.isEmpty())
                        novoNome = clienteAtual.getNome();

                    System.out.print("Novo CPF [" + clienteAtual.getCpf() + "]: ");
                    String novoCPF = sc.nextLine();
                    if (novoCPF.isEmpty())
                        novoCPF = clienteAtual.getCpf();

                    System.out.print("Novo telefone [" + clienteAtual.getTelefone() + "]: ");
                    String novoTelefone = sc.nextLine();
                    if (novoTelefone.isEmpty())
                        novoTelefone = clienteAtual.getTelefone();

                    System.out.print("Novo endereço [" + clienteAtual.getEndereco() + "]: ");
                    String novoEndereco = sc.nextLine();
                    if (novoEndereco.isEmpty())
                        novoEndereco = clienteAtual.getEndereco();

                    System.out.print("Nova CNH [" + clienteAtual.getCNH() + "]: ");
                    String novaCnh = sc.nextLine();
                    if (novaCnh.isEmpty())
                        novaCnh = clienteAtual.getCNH();

                    System.out.print("Novo tipo CNH [" + clienteAtual.getTipoCNH() + "]: ");
                    String novoTipoCNH = sc.nextLine();
                    if (novoTipoCNH.isEmpty())
                        novoTipoCNH = clienteAtual.getTipoCNH();

                    System.out.print("Nova data de nascimento [" + clienteAtual.getDataNascimento() + "]: ");
                    String novaDataNasc = sc.nextLine();
                    if (novaDataNasc.isEmpty())
                        novaDataNasc = clienteAtual.getDataNascimento();

                    Cliente cEditar = new Cliente(novoNome, novoCPF, novoTelefone, novoEndereco, novaCnh, novoTipoCNH,
                            novaDataNasc);
                    crudCliente.editar(cEditar);

                }

                case 3 -> { // MOSTRAR
                    System.out.println(">>> Mostrando clientes...");
                    crudCliente.mostrar(); // mostra todos os clientes cadastrados
                    // System.out.print("Informe o CPF do cliente: ");
                    // String cpfMostrar = sc.nextLine();
                    // Cliente cMostrar = new Cliente("", cpfMostrar, "", "", "", "", "");
                    // crudCliente.mostrar(cMostrar);
                }

                case 4 -> { // EXCLUIR
                    System.out.println(">>> Excluindo cliente...");
                    System.out.print("Informe o CPF do cliente: ");
                    String cpfExcluir = sc.nextLine();
                    Cliente cExcluir = new Cliente("", cpfExcluir, "", "", "", "", "");
                    crudCliente.excluir(cExcluir);
                }

                case 5 -> { // LISTAR
                    System.out.println(">>> Listando todos os clientes...");
                    crudCliente.mostrar();
                }

                case 0 -> System.out.println("Voltando ao menu principal...");

                default -> System.out.println("Opção inválida no submenu de cliente!");
            }
        } while (opCliente != 0);
    }
}
