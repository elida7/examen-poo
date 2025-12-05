package observer;

import java.util.ArrayList;
import java.util.List;
import model.Vehiculo;

/**
 * Clase Observable que implementa el patrón Observer
 * Notifica a los observadores sobre cambios en los vehículos
 */
public class Observable {
    private List<Observer> observadores;

    public Observable() {
        this.observadores = new ArrayList<>();
    }

    /**
     * Agrega un observador a la lista
     */
    public void agregarObservador(Observer observador) {
        if (!observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    /**
     * Elimina un observador de la lista
     */
    public void eliminarObservador(Observer observador) {
        observadores.remove(observador);
    }

    /**
     * Notifica a todos los observadores sobre un vehículo creado
     */
    public void notificarVehiculoCreado(Vehiculo vehiculo) {
        for (Observer observador : observadores) {
            observador.vehiculoCreado(vehiculo);
        }
    }

    /**
     * Notifica a todos los observadores sobre un vehículo seleccionado
     */
    public void notificarVehiculoSeleccionado(Vehiculo vehiculo) {
        for (Observer observador : observadores) {
            observador.vehiculoSeleccionado(vehiculo);
        }
    }
}


