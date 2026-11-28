package org.example;

import java.util.Comparator;

public class BST<E, K> {
    private BSTNode<E, K> root;
    private final Comparator<K> cmp;

    public BST(Comparator<K> cmp) {
        this.cmp = cmp;
    }

    public BST(BSTNode<E, K> root, Comparator<K> cmp) {
        this(cmp);
        iniciarRaiz(root);
    }

    public BSTNode<E, K> buscar(K clave) {
        if (estaVacio()) {
            return null;
        }

        int comparacion = cmp.compare(clave, root.getClave());
        if (comparacion == 0) {
            return root;
        }
        if (comparacion > 0) {
            return root.getDer().buscar(clave);
        }
        return root.getIzq().buscar(clave);
    }

    public boolean estaVacio() {
        return root == null;
    }

    public boolean insertar(BSTNode<E, K> hijo) {
        if (estaVacio()) {
            iniciarRaiz(hijo);
            return true;
        }

        int comparacion = cmp.compare(hijo.getClave(), root.getClave());
        if (comparacion > 0) {
            return root.getDer().insertar(hijo);
        }
        if (comparacion < 0) {
            return root.getIzq().insertar(hijo);
        }
        return false;
    }

    private void iniciarRaiz(BSTNode<E, K> nodo) {
        root = nodo;
        root.setIzq(new BST<>(cmp));
        root.setDer(new BST<>(cmp));
    }

    public void recorrer() {
        if (estaVacio()) {
            return;
        }

        System.out.println(root.getValor());
        root.getIzq().recorrer();
        root.getDer().recorrer();
    }

    public void eliminar(K clave) {
        if (estaVacio()) {
            return;
        }

        int comparacion = cmp.compare(clave, root.getClave());
        if (comparacion > 0) {
            root.getDer().eliminar(clave);
        } else if (comparacion < 0) {
            root.getIzq().eliminar(clave);
        } else if (root.getIzq().estaVacio() && root.getDer().estaVacio()) {
            root = null;
        } else if (!root.getIzq().estaVacio()) {
            BST<E, K> reemplazo = getMayorMenores();
            root.setClave(reemplazo.root.getClave());
            root.setValor(reemplazo.root.getValor());
            reemplazo.root = reemplazo.root.getIzq().root;
        } else {
            BST<E, K> reemplazo = getMenorMayores();
            root.setClave(reemplazo.root.getClave());
            root.setValor(reemplazo.root.getValor());
            reemplazo.root = reemplazo.root.getDer().root;
        }
    }

    BST<E, K> getMayorMenores() {
        BST<E, K> menores = root.getIzq();
        while (!menores.root.getDer().estaVacio()) {
            menores = menores.root.getDer();
        }
        return menores;
    }

    BST<E, K> getMenorMayores() {
        BST<E, K> mayores = root.getDer();
        while (!mayores.root.getIzq().estaVacio()) {
            mayores = mayores.root.getIzq();
        }
        return mayores;
    }
}
