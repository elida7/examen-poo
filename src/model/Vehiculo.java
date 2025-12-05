package model;

/**
 * Clase abstracta Vehiculo - Demuestra Abstracción y Herencia
 * Base para todos los tipos de vehículos
 */
public abstract class Vehiculo {
    // Encapsulación: atributos privados
    private String marca;
    private String color;
    private String modelo;
    private int año;
    
    // Contador estático para IDs únicos y letras
    private static int contadorId = 1;
    private static int contadorLetra = 0;
    private int id;
    private char letra; // A, B, C, etc.

    public Vehiculo(String marca, String color, String modelo, int año) {
        this.id = contadorId++;
        this.letra = (char)('A' + contadorLetra++);
        this.marca = marca;
        this.color = color;
        this.modelo = modelo;
        this.año = año;
    }

    // Getters y Setters (Encapsulación)
    public int getId() {
        return id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAño() {
        return año;
    }

    public void setAño(int año) {
        this.año = año;
    }

    // Método abstracto - Polimorfismo
    public abstract String getTipo();

    // Método para obtener letra del vehículo
    public char getLetra() {
        return letra;
    }

    // Método abstracto para obtener descripción específica del tipo
    public abstract String getDescripcionCompleta();

    // Método para obtener descripción completa (más humano)
    public String getDescripcion() {
        return getDescripcionCompleta();
    }

    @Override
    public String toString() {
        return "Vehiculo " + letra + " - " + getTipo();
    }
}

