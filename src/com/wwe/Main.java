package com.wwe;

import java.util.*;
import java.util.function.Function;

public class Main {

    public static void main(String[] args) {

        // 🔥 Ahora algunos luchadores están en WrestleMania
        Luchador l1 = new Luchador("John Cena", Categoria.JUNIOR, Evento.WrestleMania);
        Luchador l2 = new Luchador("Rey Mysterio", Categoria.JUNIOR, Evento.RoyalRumble);
        Luchador l3 = new Luchador("Edge", Categoria.JUNIOR, Evento.WrestleMania);
        Luchador l4 = new Luchador("Orton", Categoria.JUNIOR, Evento.RoyalRumble);
        Luchador l5 = new Luchador("Rollins", Categoria.JUNIOR, Evento.WrestleMania);

        // Campeonatos
        for (int i = 1; i <= 5; i++) {
            l1.agregarCampeonato(i);
            l2.agregarCampeonato(i + 1);
            l3.agregarCampeonato(i + 2);
            l4.agregarCampeonato(i + 3);
            l5.agregarCampeonato(i + 4);
        }

        // Stack
        Stack<Luchador> luchadores = new Stack<>();
        luchadores.add(l1);
        luchadores.add(l2);
        luchadores.add(l3);
        luchadores.add(l4);
        luchadores.add(l5);

        // Entrenador
        Entrenador entrenador = new Entrenador("Triple H", Categoria.JUNIOR, Evento.RoyalRumble);
        Deque<Luchador> dequeEntrenador = new ArrayDeque<>(luchadores);
        entrenador.setLuchadores(dequeEntrenador);

        // =========================
        // PUNTO 2
        // =========================

        System.out.println();

        System.out.println("=== ListIterator (Stack) ===");
        ListIterator<Luchador> listIterator = luchadores.listIterator();

        while (listIterator.hasNext()) {
            Luchador l = listIterator.next();
            System.out.println(l.getNombre() + " - " + l.getCategoria() + " - " + l.getEvento());
        }

        System.out.println("\n=== Iterator (Deque) ===");
        Iterator<Luchador> iterator = entrenador.getLuchadores().iterator();

        while (iterator.hasNext()) {
            Luchador l = iterator.next();
            System.out.println(l.getNombre() + " - " + l.getCategoria() + " - " + l.getEvento());
        }

        // =========================
        // PUNTO 3 (YA FUNCIONA)
        // =========================

        Deque<Luchador> dequeLuchadores = new ArrayDeque<>(luchadores);

        System.out.println("\n=== Luchadores en WrestleMania ===");

        dequeLuchadores.stream()
                .filter(l -> l.getEvento() == Evento.WrestleMania)
                .forEach(l -> System.out.println(l.getNombre()));

        // =========================
        // PUNTO 4
        // =========================

        Function<Luchador, Integer> sumaCampeonatos = (luchador) -> {
            int suma = 0;
            for (int c : luchador.getCampeonatos()) {
                suma += c;
            }
            return suma;
        };
        System.out.println();

        // =========================
        // PUNTO 5
        // =========================

        l1.verTotalCampeonatos(sumaCampeonatos);
    }
}