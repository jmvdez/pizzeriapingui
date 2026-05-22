package models;

public class Topping extends Ingrediente {

    public Topping(String nombre, double precio) {
        super(nombre, precio);
    }

    @Override
    public void cocinar() {
        System.out.println("Cocinando topping: " + getNombre());
    }
}