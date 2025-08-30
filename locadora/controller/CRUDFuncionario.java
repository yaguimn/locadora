package controller;

import java.util.ArrayList;
import java.util.List;

import model.Funcionario;

public class CRUDFuncionario extends CRUD<Funcionario> {
    // lista para armazenar Funcionarios
    private List<Funcionario> listaFuncionarios = new ArrayList<>();

    public void salvar(Funcionario obj) {
        listaFuncionarios.add(obj);
        System.out.println(">>> Funcionario salvo com sucesso");
        mostrar(obj);
    }

    @Override
    public void editar(Funcionario obj) {
        for (int i = 0; i < listaFuncionarios.size(); i++) { // LAÇO COM O TAMANHO DA LISTA

            Funcionario FuncionarioExistente = listaFuncionarios.get(i);

            // if (FuncionarioExistente.getCpf() == obj.getCpf())

            if (FuncionarioExistente.getCpf().equals(obj.getCpf())) { // verificar se o cpf digitado está dentro da lista
                System.out.println("DEBUG: Funcionario encontrado - " + FuncionarioExistente.getNome());

                // Atualiza os campos
                if (obj.getNome() != null && !obj.getNome().isEmpty()) {
                    System.out.println("DEBUG: Alterando nome de '" + FuncionarioExistente.getNome() + "' para '"
                            + obj.getNome() + "'");
                    FuncionarioExistente.setNome(obj.getNome());
                }

                // ADICIONAR OUTROS CAMPOS
                System.out.println(">>> Funcionario editado com sucesso!");
                mostrar(FuncionarioExistente);
                return;
            }
        }
        System.out.println(">>> Funcionario não encontrado para edição!");
    }

    public Funcionario buscarPorCpf(String cpf) {
        for (Funcionario Funcionario : listaFuncionarios) {
            if (Funcionario.getCpf().equals(cpf)) {
                return Funcionario;
            }
        }
        return null;
    }

    public void mostrar() {
        if (listaFuncionarios.isEmpty()) {
            System.out.println("Nenhum Funcionario encontrado.");
            return;
        }

        System.out.println("\n=== LISTAS DE Funcionario ===");
        System.out.println("Total de Funcionarios: " + listaFuncionarios.size());

        System.out.println("==============================");

        for (int i = 0; i < listaFuncionarios.size(); i++) {
            Funcionario c = listaFuncionarios.get(i);

            System.out.println("\nFuncionario " + (i + 1) + ":");
            System.out.println("Nome: " + c.getNome());
            System.out.println("CPF: " + c.getCpf());
            System.out.println("Telefone: " + c.getTelefone());
            System.out.println("Endereço: " + c.getEndereco());
            System.out.println("CNH: " + c.getMatricula());
            System.out.println("Tipo CNH: " + c.getSalario());
            System.out.println("Data de Nascimento: " + c.getDataNascimento());
            System.out.println("-------------------------");

        }

    }

    @Override
    public void excluir(Funcionario obj) {
        if (listaFuncionarios.removeIf(c -> c.getCpf().equals(obj.getCpf()))) {
            System.out.println(">>> Funcionario excluido com sucesso!");
        } else {
            System.out.println(">>> Funcionario não encontrado para exclusão!");
        }
    }
}
