package models;

import interfaces.Cocinable;

import java.util.ArrayList;
import java.util.Stack;

public class Pizza implements Cocinable {

    private String nombre;

    private ArrayList<Ingrediente> ingredientes;
    private Stack<Ingrediente> historialIngredientes;

    public Pizza(String nombre) {
        this.nombre = nombre;
        ingredientes = new ArrayList<>();
        historialIngredientes = new Stack<>();
    }

    public void agregarIngrediente(Ingrediente ingrediente) {

        ingredientes.add(ingrediente);

        historialIngredientes.push(ingrediente);

        System.out.println(ingrediente.getNombre() + " agregado.");
    }

    public void quitarUltimoIngrediente() {

        if (!historialIngredientes.isEmpty()) {

            Ingrediente eliminado = historialIngredientes.pop();

            ingredientes.remove(eliminado);

            System.out.println("Ingrediente eliminado: " + eliminado.getNombre());

        } else {
            System.out.println("No hay ingredientes para eliminar.");
        }
    }

    public ArrayList<Ingrediente> getIngredientes() {
        return ingredientes;
    }

    public void mostrarPizza() {

        System.out.println("\n=== PIZZA ACTUAL ===");

        for (Ingrediente i : ingredientes) {
            System.out.println("- " + i.getNombre());
        }
    }

    @Override
    public void cocinar() {

        System.out.println("\nCocinando pizza...\n");

        for (Ingrediente i : ingredientes) {
            i.cocinar();
        }
    }
}