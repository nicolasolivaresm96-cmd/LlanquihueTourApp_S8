package ui;

import data.GestorEntidades;
import model.ColaboradorExterno;
import model.GuiaTuristico;
import model.Vehiculo;

import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {

        GestorEntidades gestor = new GestorEntidades();
        int opcion;

        do {
            String menu = """
        1. Agregar guía turístico
        2. Agregar vehículo
        3. Agregar colaborador externo
        4. Mostrar entidades
        5. Salir
        """;

            opcion = Integer.parseInt(
                    JOptionPane.showInputDialog(menu)
            );

            switch (opcion) {

                case 1:
                    int idGuia = Integer.parseInt(
                            JOptionPane.showInputDialog("Ingrese ID del guía:")
                    );

                    String nombreGuia = JOptionPane.showInputDialog(
                            "Ingrese nombre del guía:"
                    );

                    String idioma = JOptionPane.showInputDialog(
                            "Ingrese idioma del guía:"
                    );

                    GuiaTuristico guia = new GuiaTuristico(
                            idGuia,
                            nombreGuia,
                            idioma
                    );

                    gestor.agregarEntidad(guia);

                    JOptionPane.showMessageDialog(
                            null,
                            "Guía agregado correctamente."
                    );
                    break;

                case 2:
                    int idVehiculo = Integer.parseInt(
                            JOptionPane.showInputDialog("Ingrese ID del vehículo:")
                    );

                    String nombreVehiculo = JOptionPane.showInputDialog(
                            "Ingrese nombre del vehículo:"
                    );

                    int capacidad = Integer.parseInt(
                            JOptionPane.showInputDialog("Ingrese capacidad:")
                    );

                    Vehiculo vehiculo = new Vehiculo(
                            idVehiculo,
                            nombreVehiculo,
                            capacidad
                    );

                    gestor.agregarEntidad(vehiculo);

                    JOptionPane.showMessageDialog(
                            null,
                            "Vehículo agregado correctamente."
                    );
                    break;

                case 3:
                    int idColaborador = Integer.parseInt(
                            JOptionPane.showInputDialog("Ingrese ID del colaborador:")
                    );

                    String nombreColaborador = JOptionPane.showInputDialog(
                            "Ingrese nombre del colaborador:"
                    );

                    String especialidad = JOptionPane.showInputDialog(
                            "Ingrese especialidad del colaborador:"
                    );

                    ColaboradorExterno colaborador = new ColaboradorExterno(
                            idColaborador,
                            nombreColaborador,
                            especialidad
                    );

                    gestor.agregarEntidad(colaborador);

                    JOptionPane.showMessageDialog(
                            null,
                            "Colaborador agregado correctamente."
                    );
                    break;

                case 4:
                    JOptionPane.showMessageDialog(
                            null,
                            gestor.mostrarEntidades(),
                            "Entidades registradas",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                    break;

                case 5:
                    JOptionPane.showMessageDialog(
                            null,
                            "Programa finalizado."
                    );
                    break;

                default:
                    JOptionPane.showMessageDialog(
                            null,
                            "Opción inválida."
                    );
            }

        } while (opcion != 5);
    }
}