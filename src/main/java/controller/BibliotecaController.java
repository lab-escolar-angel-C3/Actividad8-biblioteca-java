package controller;

import model.Biblioteca;
import model.Libro;
import view.BibliotecaView;
import java.time.LocalDate;

public class BibliotecaController {

    private Biblioteca datos;
    private BibliotecaView pantalla;

    public BibliotecaController() {
        datos = new Biblioteca();
        pantalla = new BibliotecaView();
    }

    public void iniciar() {
        System.out.println("Sistema de Biblioteca");
        System.out.println();

        int opcion = -1;

        while (opcion != 0) {
            pantalla.mostrarMenu();
            opcion = pantalla.leerOpcion();

            switch (opcion) {
                case 1:
                    datos.consultarLibros();
                    break;
                case 2:
                    prestar();
                    break;
                case 3:
                    devolver();
                    break;
                case 4:
                    datos.verInventario();
                    break;
                case 5:
                    buscar();
                    break;
                case 0:
                    System.out.println("Hasta luego.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
                    break;
            }
        }
    }

    private void prestar() {
        int id = pantalla.pedirId();
        if (id == -1) return;

        LocalDate fecha = pantalla.pedirFecha("Fecha limite de devolucion");
        if (fecha == null) return;

        datos.prestarLibros(id, fecha);
    }

    private void devolver() {
        int id = pantalla.pedirId();
        if (id == -1) return;

        LocalDate fecha = pantalla.pedirFecha("Fecha de entrega");
        if (fecha == null) return;

        datos.recibirDevolucion(id, fecha);
    }

    private void buscar() {
        int id = pantalla.pedirId();
        if (id == -1) return;

        Libro libro = datos.consultarLibro(id);
        if (libro != null) {
            libro.mostrarInfo();
        } else {
            System.out.println("No se encontro ese libro.");
        }
    }
}
