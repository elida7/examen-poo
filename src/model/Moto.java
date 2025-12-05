package model;

/**
 * Clase Moto - Demuestra Herencia
 * Extiende Vehiculo y sobrescribe métodos (Polimorfismo)
 */
public class Moto extends Vehiculo {
    public Moto(String marca, int año, String color) {
        super(marca, color, "", año);
    }

    @Override
    public String getTipo() {
        return "Moto";
    }

    @Override
    public String getDescripcionCompleta() {
        return "Vehiculo " + getLetra() + " es una moto marca " + getMarca() + 
               ", año " + getAño() + ", color " + getColor() + ".";
    }
}

