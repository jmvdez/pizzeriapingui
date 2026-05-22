package controllers;

import models.*;

import java.util.LinkedList;
import java.util.Queue;

public class OrdenController {

    private Queue<Orden> colaOrdenes;

    private int contadorOrdenes = 1;

    public OrdenController() {

        colaOrdenes = new LinkedList<>();
    }

    public void generarOrden() {

        Pizza pizza = new Pizza("Pizza del cliente");

        pizza.agregarIngrediente(new Base("Masa", 10));
        pizza.agregarIngrediente(new Salsa("Salsa normal", 5));
        pizza.agregarIngrediente(new Topping("Pescado", 8));

        Orden orden = new Orden(contadorOrdenes++, pizza);

        colaOrdenes.add(orden);

        System.out.println("Orden generada correctamente.");
    }

    public Orden obtenerSiguienteOrden() {

        return colaOrdenes.poll();
    }

    public boolean hayOrdenes() {

        return !colaOrdenes.isEmpty();
    }
}