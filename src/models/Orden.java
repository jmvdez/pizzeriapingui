package models;

public class Orden {

    private int numeroOrden;
    private Pizza pizzaObjetivo;

    public Orden(int numeroOrden, Pizza pizzaObjetivo) {
        this.numeroOrden = numeroOrden;
        this.pizzaObjetivo = pizzaObjetivo;
    }

    public int getNumeroOrden() {
        return numeroOrden;
    }

    public Pizza getPizzaObjetivo() {
        return pizzaObjetivo;
    }

    public void mostrarOrden() {

        System.out.println("\n===== ORDEN #" + numeroOrden + " =====");

        pizzaObjetivo.mostrarPizza();
    }
}