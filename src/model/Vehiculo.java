package model;

public class Vehiculo extends RecursoAgencia {

    private int capacidad;

    public Vehiculo(int id, String nombre, int capacidad) {
        super(id, nombre);
        this.capacidad = capacidad;
    }

    @Override
    public String mostrarResumen() {
        return "Vehículo: " + getNombre() + " - Capacidad: " + capacidad;
    }
}
