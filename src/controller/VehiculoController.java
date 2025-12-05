package controller;

import java.util.ArrayList;
import java.util.List;
import model.Vehiculo;
import observer.Observable;
import factory.VehiculoFactory;

/**
 * Controller del patrón MVC
 * Maneja la lógica de negocio y coordina Model y View
 */
public class VehiculoController {
    private List<Vehiculo> vehiculos;
    private Observable observable;

    public VehiculoController() {
        this.vehiculos = new ArrayList<>();
        this.observable = new Observable();
    }

    /**
     * Crea un nuevo Carro usando Factory Method
     */
    public Vehiculo crearCarro(String marca, int año, int capacidadAsientos, String tipoTransmision) {
        Vehiculo vehiculo = VehiculoFactory.crearCarro(marca, año, capacidadAsientos, tipoTransmision);
        vehiculos.add(vehiculo);
        observable.notificarVehiculoCreado(vehiculo);
        return vehiculo;
    }

    /**
     * Crea una nueva Moto usando Factory Method
     */
    public Vehiculo crearMoto(String marca, int año, String color) {
        Vehiculo vehiculo = VehiculoFactory.crearMoto(marca, año, color);
        vehiculos.add(vehiculo);
        observable.notificarVehiculoCreado(vehiculo);
        return vehiculo;
    }

    /**
     * Crea una nueva Bicicleta usando Factory Method
     */
    public Vehiculo crearBicicleta(String color, String tipo, String marca) {
        Vehiculo vehiculo = VehiculoFactory.crearBicicleta(color, tipo, marca);
        vehiculos.add(vehiculo);
        observable.notificarVehiculoCreado(vehiculo);
        return vehiculo;
    }

    /**
     * Obtiene todos los vehículos
     */
    public List<Vehiculo> getVehiculos() {
        return new ArrayList<>(vehiculos);
    }

    /**
     * Selecciona un vehículo por índice
     */
    public Vehiculo seleccionarVehiculo(int indice) {
        if (indice >= 0 && indice < vehiculos.size()) {
            Vehiculo vehiculo = vehiculos.get(indice);
            observable.notificarVehiculoSeleccionado(vehiculo);
            return vehiculo;
        }
        return null;
    }

    /**
     * Obtiene el observable para registrar observadores
     */
    public Observable getObservable() {
        return observable;
    }
}

