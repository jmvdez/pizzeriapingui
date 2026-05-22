package models;

public class Base extends Ingrediente {

    public Base(String nombre, double precio) {
        super(nombre, precio);
    }

    @Override
    public void cocinar() {
        System.out.println("Horneando la base: " + getNombre());
    }
}