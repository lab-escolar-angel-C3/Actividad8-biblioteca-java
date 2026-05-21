package model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Biblioteca {

    private Libro[] catalogo;
    private LocalDate[] vencimientos;
    private int cantidad;

    public Biblioteca() {
        catalogo = new Libro[50];
        vencimientos = new LocalDate[50];
        cantidad = 0;
        cargarEjemplos();
    }

    private void cargarEjemplos() {
        String[] nombres = {
            "Cien anos de soledad",
            "Don Quijote de la Mancha",
            "El principito",
            "Harry Potter 1",
            "Orgullo y prejuicio"
        };

        for (int i = 0; i < nombres.length; i++) {
            catalogo[i] = new Libro(i + 1, nombres[i]);
            cantidad++;
        }
    }

    public void consultarLibros() {
        System.out.println("Lista de libros:");
        System.out.println();
        for (int i = 0; i < cantidad; i++) {
            catalogo[i].mostrarInfo();
        }
    }

    public void prestarLibros(int id, LocalDate fechaLimite) {
        Libro libro = consultarLibro(id);

        if (libro == null) {
            System.out.println("No existe ese ID.");
            return;
        }
        if (!libro.estaLibre()) {
            System.out.println("El libro ya esta prestado.");
            return;
        }

        libro.cambiarEstado(false);
        vencimientos[id - 1] = fechaLimite;
        System.out.println("Prestado: " + libro.getNombre());
        System.out.println("Debe regresar antes de: " + fechaLimite);
    }

    public void recibirDevolucion(int id, LocalDate fechaEntrega) {
        Libro libro = consultarLibro(id);

        if (libro == null) {
            System.out.println("No existe ese ID.");
            return;
        }
        if (libro.estaLibre()) {
            System.out.println("Ese libro no estaba prestado.");
            return;
        }

        LocalDate limite = vencimientos[id - 1];
        if (limite != null && fechaEntrega.isAfter(limite)) {
            long dias = ChronoUnit.DAYS.between(limite, fechaEntrega);
            double multa = dias * 5.0;
            System.out.println("Entrega con retraso de " + dias + " dia(s).");
            System.out.println("Multa: $" + multa + " pesos");
        }

        libro.cambiarEstado(true);
        vencimientos[id - 1] = null;
        System.out.println("Devuelto: " + libro.getNombre());
    }

    public Libro consultarLibro(int id) {
        for (int i = 0; i < cantidad; i++) {
            if (catalogo[i].getNumero() == id) {
                return catalogo[i];
            }
        }
        return null;
    }

    public void verInventario() {
        int libres = 0;
        int afuera = 0;

        for (int i = 0; i < cantidad; i++) {
            if (catalogo[i].estaLibre()) {
                libres++;
            } else {
                afuera++;
            }
        }

        System.out.println("Total: " + cantidad);
        System.out.println("Disponibles: " + libres);
        System.out.println("Prestados: " + afuera);
    }
}
