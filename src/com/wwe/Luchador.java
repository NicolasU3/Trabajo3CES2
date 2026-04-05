package com.wwe;

import java.util.Stack;
import java.util.function.Function;

public class Luchador {

    private String nombre;
    private Categoria categoria;
    private Evento evento;
    private Stack<Integer> campeonatos;

    public Luchador() {
        campeonatos = new Stack<>();
    }

    public Luchador(String nombre, Categoria categoria, Evento evento) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.evento = evento;
        this.campeonatos = new Stack<>();
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public void setEvento(Evento evento) {
        this.evento = evento;
    }

    public String getNombre() {
        return nombre;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public Evento getEvento() {
        return evento;
    }

    public Stack<Integer> getCampeonatos() {
        return campeonatos;
    }

    public void agregarCampeonato(int campeonato) {
        campeonatos.push(campeonato);
    }

    // Punto 5
    public void verTotalCampeonatos(Function<Luchador, Integer> funcion) {
        int total = funcion.apply(this);
        System.out.println("Total campeonatos de " + nombre + ": " + total);
    }
}