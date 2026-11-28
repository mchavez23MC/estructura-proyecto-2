package org.example;

import java.util.Comparator;
import java.util.Objects;

public class ListaDeListas<K, V, KS extends Comparable<? super KS>, E> {
    private final TablaHash<K, ElementoLista<V, KS, E>> elementos = new TablaHash<>();

    public boolean add(K clave, V valor) {
        BST<E, KS> lista = new BST<>(Comparator.<KS>naturalOrder());
        return elementos.insertar(clave, new ElementoLista<>(valor, lista));
    }

    public boolean addToList(K claveLista, KS clave, E valor) {
        ElementoLista<V, KS, E> elemento = buscarLista(claveLista);
        if (elemento == null) {
            return false;
        }

        Objects.requireNonNull(clave, "La clave de la lista no puede ser nula");
        return elemento.getLista().insertar(new BSTNode<>(clave, valor));
    }

    public ElementoLista<V, KS, E> buscarLista(K clave) {
        return elementos.buscar(clave);
    }
}
