/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tienda;

/**
 *
 * @author USUARIO
 */
       import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Tienda {

    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        List<Double> carrito = new ArrayList<>();
        int opcion;

        do {
            mostrarMenu();
            opcion = leerOpcion(sc);

            switch (opcion) {
                case 1:
                    seleccionarYAgregarProducto(carrito, sc);
                    break;
                case 2:
                    mostrarCarrito(carrito);
                    break;
                case 3:
                    procesarPago(carrito, sc);
                    break;
                case 4:
                    System.out.println("Gracias por visitar Tienda.");
                    break;
                default:
                    System.out.println("Opción no válida, inténtelo de nuevo.");
            }
        } while (opcion != 4);

        sc.close();
    }

    static void mostrarMenu() {
        System.out.println("\n--- Menú Tienda ---");
        System.out.println("1. Agregar producto");
        System.out.println("2. Mostrar carrito");
        System.out.println("3. Pagar");
        System.out.println("4. Salir");
        System.out.print("Seleccione una opción: ");
    }

    // Lee línea completa y parsea a entero (más robusto que nextInt())
    static int leerOpcion(Scanner sc) {
        while (true) {
            String line = sc.nextLine();
            try {
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.print("Entrada inválida. Ingrese un número: ");
            }
        }
    }

    static void seleccionarYAgregarProducto(List<Double> carrito, Scanner sc) {
        System.out.println("\nSeleccione producto:");
        System.out.println("1. Agua $0.50");
        System.out.println("2. Galletas $1.20");
        System.out.println("3. Jugo $0.80");
        System.out.print("Ingrese opción de producto: ");

        int prod = leerOpcion(sc);
        double precio;
        switch (prod) {
            case 1: precio = 0.50; break;
            case 2: precio = 1.20; break;
            case 3: precio = 0.80; break;
            default:
                System.out.println("Producto inválido, no se agregó.");
                return;
        }
        agregarProducto(carrito, precio);
    }

    static void agregarProducto(List<Double> carrito, double precio) {
        carrito.add(precio);
        System.out.println("Producto agregado: $" + String.format("%.2f", precio)
                           + " | Cantidad en carrito: " + carrito.size());
    }

    static void mostrarCarrito(List<Double> carrito) {
        if (carrito.isEmpty()) {
            System.out.println("Carrito vacío.");
            return;
        }
        System.out.println("\n--- Contenido del carrito ---");
        double subtotal = 0;
        int i = 1;
        for (double p : carrito) {
            System.out.println(i++ + ". $" + String.format("%.2f", p));
            subtotal += p;
        }
        System.out.println("Subtotal: $" + String.format("%.2f", subtotal));
    }

    // renombrado para evitar confusiones con variables
    static double calcularTotal(double base, double impuesto) {
        return base + base * impuesto;
    }

    static boolean validarCorreo(String correo) {
        if (correo == null) return false;
        correo = correo.trim();
        if (!correo.contains("@") || !correo.contains(".")) return false;
        if (correo.startsWith("@") || correo.startsWith(".") || correo.endsWith("@") || correo.endsWith(".")) return false;
        return true;
    }

    static void confirmarCompra(String correo, double total) {
        System.out.println("\n--- REPORTE DE COMPRA ---");
        System.out.println("Correo: " + correo);
        System.out.println("Total a pagar: $" + String.format("%.2f", total));
        System.out.println("¡Gracias por su compra!");
    }

    static void procesarPago(List<Double> carrito, Scanner sc) {
        if (carrito.isEmpty()) {
            System.out.println("El carrito está vacío. Agregue productos antes de pagar.");
            return;
        }

        double subtotal = 0;
        for (double p : carrito) subtotal += p;

        double total = calcularTotal(subtotal, 0.12);

        System.out.println("\nSubtotal: $" + String.format("%.2f", subtotal));
        System.out.println("IVA (12%): $" + String.format("%.2f", subtotal * 0.12));
        System.out.println("Total a pagar: $" + String.format("%.2f", total));

        System.out.print("Ingrese su correo para confirmar la compra: ");
        String correo = sc.nextLine();
        while (!validarCorreo(correo)) {
            System.out.print("Correo inválido. Ingrese un correo válido: ");
            correo = sc.nextLine();
        }

        confirmarCompra(correo, total);
        carrito.clear();
    }
}

    

