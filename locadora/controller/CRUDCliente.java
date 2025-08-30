package controller;

import java.util.ArrayList;
import java.util.List;

import model.Cliente;

public class CRUDCliente extends CRUD<Cliente> {
    // lista para armazenar clientes
    private List<Cliente> listaClientes = new ArrayList<>();

    public void salvar(Cliente obj) {
        listaClientes.add(obj);
        System.out.println(">>> Cliente salvo com sucesso");
        mostrar(obj);
    }

    @Override
    public void editar(Cliente obj) {
        for (int i = 0; i < listaClientes.size(); i++) { // LAÇO COM O TAMANHO DA LISTA

            Cliente clienteExistente = listaClientes.get(i);

            // if (clienteExistente.getCpf() == obj.getCpf())

            if (clienteExistente.getCpf().equals(obj.getCpf())) { // verificar se o cpf digitado está dentro da lista
                System.out.println("DEBUG: Cliente encontrado - " + clienteExistente.getNome());

                // Atualiza os campos
                if (obj.getNome() != null && !obj.getNome().isEmpty()) {
                    System.out.println("DEBUG: Alterando nome de '" + clienteExistente.getNome() + "' para '"
                            + obj.getNome() + "'");
                    clienteExistente.setNome(obj.getNome());
                }

                // ADICIONAR OUTROS CAMPOS
                System.out.println(">>> Cliente editado com sucesso!");
                mostrar(clienteExistente);
                return;
            }
        }
        System.out.println(">>> Cliente não encontrado para edição!");
    }

    public Cliente buscarPorCpf(String cpf) {
        for (Cliente cliente : listaClientes) {
            if (cliente.getCpf().equals(cpf)) {
                return cliente;
            }
        }
        return null;
    }

    public void mostrar() {
        if (listaClientes.isEmpty()) {
            System.out.println("Nenhum cliente encontrado.");
            return;
        }

        System.out.println("\n=== LISTAS DE CLIENTE ===");
        System.out.println("Total de clientes: " + listaClientes.size());

        System.out.println("==============================");

        for (int i = 0; i < listaClientes.size(); i++) {
            Cliente c = listaClientes.get(i);

            System.out.println("\nCLIENTE " + (i + 1) + ":");
            System.out.println("Nome: " + c.getNome());
            System.out.println("CPF: " + c.getCpf());
            System.out.println("Telefone: " + c.getTelefone());
            System.out.println("Endereço: " + c.getEndereco());
            System.out.println("CNH: " + c.getCNH());
            System.out.println("Tipo CNH: " + c.getTipoCNH());
            System.out.println("Data de Nascimento: " + c.getDataNascimento());
            System.out.println("-------------------------");

        }

    }

    @Override
    public void excluir(Cliente obj) {
        if (listaClientes.removeIf(c -> c.getCpf().equals(obj.getCpf()))) {
            System.out.println(">>> Cliente excluido com sucesso!");
        } else {
            System.out.println(">>> Cliente não encontrado para exclusão!");
        }
    }
}
