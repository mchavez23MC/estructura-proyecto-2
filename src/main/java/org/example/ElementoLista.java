package org.example;

public class ElementoLista<V, K, E> {
    private final V valor;
    private final BST<E, K> lista;

    ElementoLista(V valor, BST<E, K> lista) {
        this.valor = valor;
        this.lista = lista;
    }

    public V getValor() {
        return valor;
    }

    public BST<E, K> getLista() {
        return lista;
    }
}
