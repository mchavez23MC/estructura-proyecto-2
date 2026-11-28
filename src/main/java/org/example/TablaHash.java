package org.example;

import java.util.Objects;

class TablaHash<K, V> {
    private Object[] cubetas = new Object[11];
    private int cantidad;

    boolean insertar(K clave, V valor) {
        Objects.requireNonNull(clave, "La clave no puede ser nula");
        int indice = localizar(clave);
        if (cubetas[indice] != null) {
            return false;
        }

        if ((cantidad + 1L) * 10 > cubetas.length * 7L) {
            redimensionar();
            indice = localizar(clave);
        }

        cubetas[indice] = new Entrada<>(clave, valor);
        cantidad++;
        return true;
    }

    V buscar(K clave) {
        Objects.requireNonNull(clave, "La clave no puede ser nula");
        Entrada<K, V> entrada = comoEntrada(cubetas[localizar(clave)]);
        return entrada == null ? null : entrada.valor();
    }

    private int localizar(K clave) {
        int indice = Math.floorMod(clave.hashCode(), cubetas.length);
        Entrada<K, V> entrada = comoEntrada(cubetas[indice]);
        while (entrada != null && !entrada.clave().equals(clave)) {
            indice = (indice + 1) % cubetas.length;
            entrada = comoEntrada(cubetas[indice]);
        }
        return indice;
    }

    private void redimensionar() {
        Object[] anteriores = cubetas;
        cubetas = new Object[anteriores.length * 2 + 1];
        for (Object cubeta : anteriores) {
            if (cubeta != null) {
                Entrada<K, V> entrada = comoEntrada(cubeta);
                cubetas[localizar(entrada.clave())] = entrada;
            }
        }
    }

    @SuppressWarnings("unchecked")
    private Entrada<K, V> comoEntrada(Object cubeta) {
        return (Entrada<K, V>) cubeta;
    }

    private record Entrada<K, V>(K clave, V valor) {
    }
}
