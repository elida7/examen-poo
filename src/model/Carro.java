package model;

/**
 * Clase Carro - Demuestra Herencia
 * Extiende Vehiculo y sobrescribe métodos (Polimorfismo)
 */
public class Carro extends Vehiculo {
    private int capacidadAsientos;
    private String tipoTransmision; // "Automático" o "Sincrónico"

    public Carro(String marca, int año, int capacidadAsientos, String tipoTransmision) {
        super(marca, "", "", año);
        this.capacidadAsientos = capacidadAsientos;
        this.tipoTransmision = tipoTransmision;
    }

    @Override
    public String getTipo() {
        return "Carro";
    }

    public int getCapacidadAsientos() {
        return capacidadAsientos;
    }

    public String getTipoTransmision() {
        return tipoTransmision;
    }

    @Override
    public String getDescripcionCompleta() {
        return "Vehiculo " + getLetra() + " es un carro marca " + getMarca() + 
               ", año " + getAño() + ", con capacidad para " + capacidadAsientos + 
               " asientos y transmisión " + tipoTransmision.toLowerCase() + ".";
    }
}

