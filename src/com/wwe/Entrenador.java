package com.wwe;

import java.util.ArrayDeque;
import java.util.Deque;

public class Entrenador {

    private String nombre;
    private Categoria categoria;
    private Evento evento;
    private Deque<Luchador> luchadores;

    public Entrenador() {
        luchadores = new ArrayDeque<>();
    }

    public Entrenador(String nombre, Categoria categoria, Evento evento) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.evento = evento;
        this.luchadores = new ArrayDeque<>();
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

    public void setLuchadores(Deque<Luchador> luchadores) {
        this.luchadores = luchadores;
    }

    public Deque<Luchador> getLuchadores() {
        return luchadores;
    }
}