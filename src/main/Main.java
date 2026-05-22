#Kenneth Maldonado - 241295
package main;

import controllers.OrdenController;
import controllers.PizzaController;

import models.*;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        OrdenController ordenController = new OrdenController();

        PizzaController pizzaController = new PizzaController();

        Pizza pizzaJugador = new Pizza("Pizza del jugador");

        Orden ordenActual = null;

        int opcion;

        do {

            System.out.println("\n====== PIZZERIA PINGUINO ======");

            System.out.println("1. Generar orden");
            System.out.println("2. Obtener siguiente orden");
            System.out.println("3. Agregar ingrediente");
            System.out.println("4. Quitar ultimo ingrediente");
            System.out.println("5. Ver pizza");
            System.out.println("6. Cocinar pizza");
            System.out.println("7. Enviar pizza");
            System.out.println("8. Salir");

            System.out.print("Seleccione una opcion: ");

            opcion = sc.nextInt();

            switch (opcion) {

                case 1:

                    ordenController.generarOrden();

                    break;

                case 2:

                    if (ordenController.hayOrdenes()) {

                        ordenActual = ordenController.obtenerSiguienteOrden();

                        ordenActual.mostrarOrden();

                    } else {

                        System.out.println("No hay ordenes.");
                    }

                    break;

                case 3:
                    if (ordenActual == null) {
                        System.out.println("Primero debes obtener una orden.");
                        break;
                    }
                    System.out.println("\nIngredientes:");

                    System.out.println("1. Masa");
                    System.out.println("2. Salsa normal");
                    System.out.println("3. Pescado");
                    System.out.println("4. Camaron");
                    System.out.println("5. Alga");

                    int ingrediente = sc.nextInt();

                    switch (ingrediente) {

                        case 1:
                            pizzaJugador.agregarIngrediente(
                                    new Base("Masa", 10));
                            break;

                        case 2:
                            pizzaJugador.agregarIngrediente(
                                    new Salsa("Salsa normal", 5));
                            break;

                        case 3:
                            pizzaJugador.agregarIngrediente(
                                    new Topping("Pescado", 8));
                            break;

                        case 4:
                            pizzaJugador.agregarIngrediente(
                                    new Topping("Camaron", 7));
                            break;

                        case 5:
                            pizzaJugador.agregarIngrediente(
                                    new Topping("Alga", 4));
                            break;

                        default:
                            System.out.println("Ingrediente invalido.");
                    }

                    break;

                case 4:

                    pizzaJugador.quitarUltimoIngrediente();

                    break;

                case 5:

                    pizzaJugador.mostrarPizza();

                    break;

                case 6:

                    pizzaJugador.cocinar();

                    break;

                case 7:

                    if (ordenActual == null) {

                        System.out.println("No hay orden actual.");

                    } else {

                        boolean correcta = pizzaController.compararPizzas(
                                pizzaJugador,
                                ordenActual.getPizzaObjetivo()
                        );

                        if (correcta) {

                            System.out.println("Pedido entregado correctamente.");

                        } else {

                            System.out.println("La pizza no coincide con la orden.");
                        }

                        pizzaJugador = new Pizza("Nueva Pizza");
                    }

                    break;

                case 8:

                    System.out.println("Saliendo del sistema...");

                    break;

                default:

                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 8);
    }
}
