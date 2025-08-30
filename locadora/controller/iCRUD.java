package controller;

//INTERFACE = APLICAÇÃO POLIMORFISMO

public interface iCRUD<Tipo> { //implementação dados genéricos
    void gravar(Tipo obj);

    void mostrar(Tipo obj);

    void editar(Tipo obj);

    void excluir(Tipo obj);
}
