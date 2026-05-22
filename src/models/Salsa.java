package models;

public class Salsa extends Ingrediente {

    public Salsa(String nombre, double precio) {
        super(nombre, precio);
    }

    @Override
    public void cocinar() {
        System.out.println("Aplicando salsa: " + getNombre());
    }
}