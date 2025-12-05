package factory;

import model.Vehiculo;
import model.Carro;
import model.Moto;
import model.Bicicleta;

/**
 * Factory Method Pattern (Patrón Creacional)
 * Crea diferentes tipos de vehículos sin exponer la lógica de creación
 */
public class VehiculoFactory {
    
    public enum TipoVehiculo {
        CARRO,
        MOTO,
        BICICLETA
    }

    /**
     * Factory Method que crea un Carro
     */
    public static Vehiculo crearCarro(String marca, int año, int capacidadAsientos, String tipoTransmision) {
        return new Carro(marca, año, capacidadAsientos, tipoTransmision);
    }

    /**
     * Factory Method que crea una Moto
     */
    public static Vehiculo crearMoto(String marca, int año, String color) {
        return new Moto(marca, año, color);
    }

    /**
     * Factory Method que crea una Bicicleta
     */
    public static Vehiculo crearBicicleta(String color, String tipo, String marca) {
        return new Bicicleta(color, tipo, marca);
    }
}

