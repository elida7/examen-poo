package observer;

import model.Vehiculo;

/**
 * Interfaz Observer del patrón Observer
 * Define el método que debe implementar cualquier observador
 */
public interface Observer {
    /**
     * Método llamado cuando se crea un nuevo vehículo
     */
    void vehiculoCreado(Vehiculo vehiculo);

    /**
     * Método llamado cuando se selecciona un vehículo
     */
    void vehiculoSeleccionado(Vehiculo vehiculo);
}


