package model;

public class Libro {

    private int numero;
    private String nombre;
    private boolean libre;

    public Libro(int numero, String nombre) {
        this.numero = numero;
        this.nombre = nombre;
        this.libre = true;
    }

    public void mostrarInfo() {
        System.out.println("ID: " + numero);
        System.out.println("Nombre: " + nombre);
        System.out.println("Estado: " + (libre ? "disponible" : "prestado"));
        System.out.println();
    }

    public void cambiarEstado(boolean valor) {
        this.libre = valor;
    }

    public boolean estaLibre() {
        return libre;
    }

    public int getNumero() {
        return numero;
    }

    public String getNombre() {
        return nombre;
    }
}
