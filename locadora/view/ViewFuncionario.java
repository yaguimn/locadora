package view;

import controller.CRUDFuncionario;
import java.util.Scanner;
import model.Funcionario;

public class ViewFuncionario {
    // SUBMENU DO Funcionario
    public static void menuFuncionario(Scanner sc) {
        int opFuncionario;
        
        // estrutura para menu interativo

        CRUDFuncionario crudFuncionario = new CRUDFuncionario(); //Instancia Unica para todas as operações

        do {
            System.out.println("===================================");
            System.out.println("           ÁREA DO Funcionario         ");
            System.out.println("===================================");
            System.out.println(" [1] Cadastrar Funcionario");
            System.out.println(" [2] Editar Funcionario");
            System.out.println(" [3] Mostrar Funcionario");
            System.out.println(" [4] Excluir Funcionario");
            System.out.println(" [5] Listar Todos os Funcionarios");
            System.out.println(" [0] Voltar ao menu principal");

            System.out.print("Digite sua opção: ");
            opFuncionario = sc.nextInt();

            sc.nextLine(); // consumir quebra de linha

            switch (opFuncionario) {
                case 1 -> { // CADASTRAR
                    System.out.println(">>> Cadastrando Funcionario...");
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("CPF: ");
                    String cpf = sc.nextLine();
                    System.out.print("Telefone: ");
                    String telefone = sc.nextLine();
                    System.out.print("Endereço: ");
                    String endereco = sc.nextLine();
                    System.out.print("Matricula: ");
                    String cnh = sc.nextLine();
                    System.out.print("Salario: ");
                    String tipoCNH = sc.nextLine();
                    System.out.print("Data de Nascimento: ");
                    String dataNasc = sc.nextLine();

                    Funcionario c = new Funcionario(nome, cpf, telefone, endereco, cargo, matricula, salario, dataNascimento);
                    crudFuncionario.salvar(c);
                }

                case 2 -> { // EDITAR

                    System.out.println(">>> Editando Funcionario...");
                    System.out.print("Informe o CPF do Funcionario que deseja editar: ");
                    String cpfEditar = sc.nextLine();

                    // Buscar o Funcionario atual
                    Funcionario FuncionarioAtual = crudFuncionario.buscarPorCpf(cpfEditar);
                    if (FuncionarioAtual == null) {
                        System.out.println(">>> Funcionario não encontrado!");
                        continue;
                    }

                    // Mostrar dados atuais
                    System.out.println("\nDados atuais do Funcionario:");
                    System.out.println("Nome: " + FuncionarioAtual.getNome());
                    System.out.println("CPF: " + FuncionarioAtual.getCpf());
                    System.out.println("Telefone: " + FuncionarioAtual.getTelefone());
                    System.out.println("Endereço: " + FuncionarioAtual.getEndereco());
                    System.out.println("CNH: " + FuncionarioAtual.getMatricula());
                    System.out.println("Tipo CNH: " + FuncionarioAtual.getSalario());
                    System.out.println("Data de Nascimento: " + FuncionarioAtual.getDataNascimento());

                    System.out.println("\nDigite os novos dados (pressione Enter para manter o valor atual):");

                    System.out.print("Novo nome [" + FuncionarioAtual.getNome() + "]: ");
                    String novoNome = sc.nextLine();
                    if (novoNome.isEmpty())
                        novoNome = FuncionarioAtual.getNome();

                    System.out.print("Novo CPF [" + FuncionarioAtual.getCpf() + "]: ");
                    String novoCPF = sc.nextLine();
                    if (novoCPF.isEmpty())
                        novoCPF = FuncionarioAtual.getCpf();

                    System.out.print("Novo telefone [" + FuncionarioAtual.getTelefone() + "]: ");
                    String novoTelefone = sc.nextLine();
                    if (novoTelefone.isEmpty())
                        novoTelefone = FuncionarioAtual.getTelefone();

                    System.out.print("Novo endereço [" + FuncionarioAtual.getEndereco() + "]: ");
                    String novoEndereco = sc.nextLine();
                    if (novoEndereco.isEmpty())
                        novoEndereco = FuncionarioAtual.getEndereco();

                    System.out.print("Nova CNH [" + FuncionarioAtual.getMatricula() + "]: ");
                    String novaCnh = sc.nextLine();
                    if (novaCnh.isEmpty())
                        novaCnh = FuncionarioAtual.getMatricula();

                    System.out.print("Novo tipo CNH [" + FuncionarioAtual.getSalario() + "]: ");
                    String novoTipoCNH = sc.nextLine();
                    if (novoTipoCNH.isEmpty())
                        novoTipoCNH = FuncionarioAtual.getSalario();

                    System.out.print("Nova data de nascimento [" + FuncionarioAtual.getDataNascimento() + "]: ");
                    String novaDataNasc = sc.nextLine();
                    if (novaDataNasc.isEmpty())
                        novaDataNasc = FuncionarioAtual.getDataNascimento();

                    Funcionario cEditar = new Funcionario(novoNome, novoCPF, novoTelefone, novoEndereco, novaCnh, novoTipoCNH,
                            novaDataNasc);
                    crudFuncionario.editar(cEditar);

                }

                case 3 -> { // MOSTRAR
                    System.out.println(">>> Mostrando Funcionarios...");
                    crudFuncionario.mostrar(); // mostra todos os Funcionarios cadastrados
                    // System.out.print("Informe o CPF do Funcionario: ");
                    // String cpfMostrar = sc.nextLine();
                    // Funcionario cMostrar = new Funcionario("", cpfMostrar, "", "", "", "", "");
                    // crudFuncionario.mostrar(cMostrar);
                }

                case 4 -> { // EXCLUIR
                    System.out.println(">>> Excluindo Funcionario...");
                    System.out.print("Informe o CPF do Funcionario: ");
                    String cpfExcluir = sc.nextLine();
                    Funcionario cExcluir = new Funcionario(cpfExcluir, cpfExcluir, cpfExcluir, cpfExcluir, cpfExcluir, cpfExcluir, null, cpfExcluir)
                    crudFuncionario.excluir(cExcluir);
                }

                case 5 -> { // LISTAR
                    System.out.println(">>> Listando todos os Funcionarios...");
                    crudFuncionario.mostrar();
                }

                case 0 -> System.out.println("Voltando ao menu principal...");

                default -> System.out.println("Opção inválida no submenu de Funcionario!");
            }
        } while (opFuncionario != 0);
    }
}
