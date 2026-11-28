package org.example;

public class Main {
    public static void main(String[] args) {
        ListaDeListas<Integer, Aula, String, Horario> listas = new ListaDeListas<>();
        listas.add(3, new Aula("Aula 3"));
        listas.addToList(3, "3:00 pm", new Horario("3:00 pm - Estructura de Datos"));

        ElementoLista<Aula, String, Horario> elemento = listas.buscarLista(3);
        System.out.println(elemento.getValor().nombre() + " tiene estos horarios programados:");
        elemento.getLista().recorrer();
    }
}
