package model;

public class GuiaTuristico extends RecursoAgencia {

    private String idioma;

    public GuiaTuristico(int id, String nombre, String idioma) {
        super(id, nombre);
        this.idioma = idioma;
    }

    @Override
    public String mostrarResumen() {
        return "Guía: " + getNombre() + " - Idioma: " + idioma;
    }
}