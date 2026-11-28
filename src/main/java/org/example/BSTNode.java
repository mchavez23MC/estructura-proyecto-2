package org.example;

public class BSTNode<E, K> {
    private E contenido;
    private K clave;
    private BST<E, K> izq;
    private BST<E, K> der;

    public BSTNode(K clave, E contenido) {
        this.contenido = contenido;
        this.clave = clave;
    }

    public E getValor() {
        return contenido;
    }

    public void setValor(E contenido) {
        this.contenido = contenido;
    }

    public K getClave() {
        return clave;
    }

    public void setClave(K clave) {
        this.clave = clave;
    }

    public BST<E, K> getIzq() {
        return izq;
    }

    public void setIzq(BST<E, K> izq) {
        this.izq = izq;
    }

    public BST<E, K> getDer() {
        return der;
    }

    public void setDer(BST<E, K> der) {
        this.der = der;
    }
}
