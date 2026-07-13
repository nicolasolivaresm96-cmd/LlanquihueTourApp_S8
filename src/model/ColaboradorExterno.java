package model;

public class ColaboradorExterno extends RecursoAgencia {

    private String especialidad;

    public ColaboradorExterno(int id, String nombre, String especialidad) {
        super(id, nombre);
        this.especialidad = especialidad;
    }

    @Override
    public String mostrarResumen() {
        return "Colaborador: " + getNombre() + " - Especialidad: " + especialidad;
    }
}
