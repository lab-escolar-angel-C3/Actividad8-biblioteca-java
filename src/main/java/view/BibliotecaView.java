package view;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class BibliotecaView {

    private Scanner entrada;
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public BibliotecaView() {
        entrada = new Scanner(System.in);
    }

    public void mostrarMenu() {
        System.out.println();
        System.out.println("1. Consultar libros");
        System.out.println("2. Prestar libro");
        System.out.println("3. Devolver libro");
        System.out.println("4. Ver inventario");
        System.out.println("5. Buscar por ID");
        System.out.println("0. Salir");
        System.out.print("Opcion: ");
    }

    public int leerOpcion() {
        try {
            return Integer.parseInt(entrada.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public int pedirId() {
        System.out.print("ID del libro: ");
        try {
            return Integer.parseInt(entrada.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("ID invalido.");
            return -1;
        }
    }

    public LocalDate pedirFecha(String texto) {
        System.out.print(texto + " (yyyy-MM-dd): ");
        try {
            return LocalDate.parse(entrada.nextLine().trim(), FORMATO);
        } catch (DateTimeParseException e) {
            System.out.println("Fecha incorrecta.");
            return null;
        }
    }

    public void imprimir(String texto) {
        System.out.println(texto);
    }
}
