package controller;

import java.util.ArrayList;
import java.util.List;

public abstract class CRUD<Tipo> implements iCRUD<Tipo> {

    protected List<Tipo> lista = new ArrayList<>();

    @Override
    public void gravar(Tipo obj) {
        lista.add(obj);
        System.out.println("Objeto criado: " + obj);
    }

    @Override
    public void mostrar(Tipo obj) {
        System.out.println("Mostrando objeto: " + obj);
    }

    @Override
    public void excluir(Tipo obj) {
        lista.remove(obj);
        System.out.println("Objeto excluido: " + obj);

    }

    @Override
    // Editar será implementado por cada classe, pois depende dos atributos de Tipo
    public abstract void editar(Tipo obj);
}
