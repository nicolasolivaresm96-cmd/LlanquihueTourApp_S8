package data;

import model.GuiaTuristico;
import model.Vehiculo;
import model.ColaboradorExterno;

import model.Registrable;

import java.util.ArrayList;

public class GestorEntidades {

    private ArrayList<Registrable> entidades;

    public GestorEntidades() {
        entidades = new ArrayList<>();
    }

    public void agregarEntidad(Registrable entidad) {
        entidades.add(entidad);
    }

    public String mostrarEntidades() {

        if (entidades.isEmpty()) {
            return "No hay entidades registradas.";
        }

        StringBuilder resultado = new StringBuilder();

        for (Registrable entidad : entidades) {

            resultado.append(entidad.mostrarResumen()).append("\n");

            if (entidad instanceof GuiaTuristico) {
                resultado.append("→ Esta entidad es un Guía Turístico.\n");
            }

            if (entidad instanceof Vehiculo) {
                resultado.append("→ Esta entidad es un Vehículo.\n");
            }

            if (entidad instanceof ColaboradorExterno) {
                resultado.append("→ Esta entidad es un Colaborador Externo.\n");
            }

            resultado.append("\n");
        }

        return resultado.toString();
    }
}