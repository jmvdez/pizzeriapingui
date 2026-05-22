package controllers;

import models.Ingrediente;
import models.Pizza;

public class PizzaController {

    public boolean compararPizzas(Pizza jugador, Pizza objetivo) {

        boolean tieneMasa = false;
        boolean tieneSalsa = false;
        boolean tienePescado = false;

        for (Ingrediente ingrediente : jugador.getIngredientes()) {

            String nombre = ingrediente.getNombre();

            if (nombre.equalsIgnoreCase("Masa")) {
                tieneMasa = true;
            }

            if (nombre.equalsIgnoreCase("Salsa normal")) {
                tieneSalsa = true;
            }

            if (nombre.equalsIgnoreCase("Pescado")) {
                tienePescado = true;
            }
        }

        if (tieneMasa && tieneSalsa && tienePescado) {

            System.out.println("\n¡Pizza correcta!");

            if (jugador.getIngredientes().size() > 3) {

                System.out.println("Ingredientes extra:");

                for (Ingrediente ingrediente : jugador.getIngredientes()) {

                    String nombre = ingrediente.getNombre();

                    if (!nombre.equalsIgnoreCase("Masa") &&
                            !nombre.equalsIgnoreCase("Salsa normal") &&
                            !nombre.equalsIgnoreCase("Pescado")) {

                        System.out.println("- " + nombre);
                    }
                }
            }

            return true;

        } else {

            System.out.println("\nLa pizza no tiene los ingredientes base obligatorios.");

            if (!tieneMasa) {
                System.out.println("Falta: Masa");
            }

            if (!tieneSalsa) {
                System.out.println("Falta: Salsa normal");
            }

            if (!tienePescado) {
                System.out.println("Falta: Pescado");
            }

            return false;
        }
    }
}