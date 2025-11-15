/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author minu
 */
import javax.swing.JOptionPane;

public class ListaDobleEnlazada {

    private NodoPagina actual;

    public void visitarPagina(String url, String titulo) {
        NodoPagina nueva = new NodoPagina(url, titulo);

        if (actual != null) {
            actual.setSiguiente(null);
            nueva.setAnterior(actual);
            actual.setSiguiente(nueva);
        }

        actual = nueva;

        JOptionPane.showMessageDialog(null,
                "Visitando:\n" + titulo + "\n(" + url + ")");
    }

    public void retroceder() {
        if (actual != null && actual.getAnterior() != null) {
            actual = actual.getAnterior();
            JOptionPane.showMessageDialog(null,
                    "Retrocediendo a:\n" + actual.getTitulo());
        } else {
            JOptionPane.showMessageDialog(null,
                    "No hay páginas anteriores.");
        }
    }

    public void avanzar() {
        if (actual != null && actual.getSiguiente() != null) {
            actual = actual.getSiguiente();
            JOptionPane.showMessageDialog(null,
                    "Avanzando a:\n" + actual.getTitulo());
        } else {
            JOptionPane.showMessageDialog(null,
                    "No hay páginas siguientes.");
        }
    }

    public void mostrarHistorial() {
        if (actual == null) {
            JOptionPane.showMessageDialog(null, "Historial vacío.");
            return;
        }

        NodoPagina temp = actual;
        while (temp.getAnterior() != null) {
            temp = temp.getAnterior();
        }

        String historial = "Hisrorial\n";

        while (temp != null) {
            historial += temp.getTitulo() + " (" + temp.getUrl() + ")\n";
            temp = temp.getSiguiente();
        }

        JOptionPane.showMessageDialog(null, historial);
    }
}

