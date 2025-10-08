import java.util.Scanner;

public class Tiendaropa {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion, cantidad;
        double valorUnitario = 0, subtotal = 0, descuento = 0, iva = 0, total = 0;
        double totalGeneral = 0;
        double IVA_PORC = 0.19;

        do {
            System.out.println("\n===== MENÚ DE COMPRAS =====");
            System.out.println("1. Camisetas  Valor: $25.000");
            System.out.println("2. Pantalones  Valor: $45.000");
            System.out.println("3. Chaquetas  Valor: $65.000");
            System.out.println("4. Salir");
            System.out.print("Digite su opción: ");
            opcion = sc.nextInt();

            if (opcion == 4) {
                break;
            }

            System.out.print("Ingrese la cantidad: ");
            cantidad = sc.nextInt();

            switch (opcion) {
                case 1:
                    valorUnitario = 25000;
                    break;
                case 2:
                    valorUnitario = 45000;
                    break;
                case 3:
                    valorUnitario = 65000;
                    break;
                default:
                    System.out.println("Opción no válida.");
                    continue;
            }

            subtotal = valorUnitario * cantidad;

            if (cantidad >= 3 && cantidad <= 4) {
                descuento = subtotal * 0.10;
            } else if (cantidad > 4) {
                descuento = subtotal * 0.15;
            } else {
                descuento = 0;
            }

            iva = (subtotal - descuento) * IVA_PORC;
            total = (subtotal - descuento) + iva;

            System.out.println("\n----- DETALLE DE COMPRA -----");
            System.out.println("Valor unitario: $" + valorUnitario);
            System.out.println("Cantidad: " + cantidad);
            System.out.println("Subtotal: $" + subtotal);
            System.out.println("Descuento: $" + descuento);
            System.out.println("IVA (19%): $" + iva);
            System.out.println("Total a pagar: $" + total);

            totalGeneral += total;

        } while (opcion != 4);

        System.out.println("\nTOTAL GENERAL DE LA COMPRA: $" + totalGeneral);
        sc.close();
    }
}