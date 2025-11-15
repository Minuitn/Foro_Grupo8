/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author minu
 */
import javax.swing.JOptionPane;
public class Main {

    public static void main(String[] args) {

        ListaDobleEnlazada historial = new ListaDobleEnlazada();
        int opcion;

        do {

            opcion = Integer.parseInt(JOptionPane.showInputDialog(
                    "Hisrorial de navegacion \n"
                    + "1. Visitar pagina\n"
                    + "2. Retroceder\n"
                    + "3. Avanzar\n"
                    + "4. Mostrar historial\n"
                    + "5. Salir\n"
                    + "Seleccione una opcino:"
            ));

            switch (opcion) {

                case 1:
                    String url = JOptionPane.showInputDialog("Ingrese la URL:");
                    String titulo = JOptionPane.showInputDialog("ingrese el titulo:");
                    historial.visitarPagina(url, titulo);
                    break;

                case 2:
                    historial.retroceder();
                    break;

                case 3:
                    historial.avanzar();
                    break;

                case 4:
                    historial.mostrarHistorial();
                    break;

                case 5:
                    JOptionPane.showMessageDialog(null, "Saliendo...");
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opcion invalida.");
            }

        } while (opcion != 5);
    }
    
}
