package models;

import interfaces.Cocinable;

public abstract class Ingrediente implements Cocinable {

    private String nombre;
    private double precio;

    public Ingrediente(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    @Override
    public abstract void cocinar();
}