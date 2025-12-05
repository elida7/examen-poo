package model;

/**
 * Clase Bicicleta - Demuestra Herencia
 * Extiende Vehiculo y sobrescribe métodos (Polimorfismo)
 */
public class Bicicleta extends Vehiculo {
    private String tipo; // Montaña, Ruta, Urbana, etc.

    public Bicicleta(String color, String tipo, String marca) {
        super(marca, color, "", 0);
        this.tipo = tipo;
    }

    @Override
    public String getTipo() {
        return "Bicicleta";
    }

    public String getTipoBicicleta() {
        return tipo;
    }

    @Override
    public String getDescripcionCompleta() {
        return "Vehiculo " + getLetra() + " es una bicicleta color " + getColor() + 
               ", tipo " + tipo + ", marca " + getMarca() + ".";
    }
}

