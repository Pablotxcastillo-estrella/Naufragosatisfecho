import java.util.Scanner;

public class Naufragosatisfecho {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int cantidad;
        double precio, subtotal, recargo, total;

        System.out.print("Cantidad: ");
        cantidad = sc.nextInt();

        System.out.print("Tipo (1=Sencilla, 2=Doble, 3=Triple): ");
        int opcion = sc.nextInt();

        if (opcion == 1) {
            precio = 20;
        } else if (opcion == 2) {
            precio = 25;
        } else {
            precio = 28;
        }

        System.out.print("Pago (1=Tarjeta, 2=Efectivo): ");
        int forma = sc.nextInt();

        subtotal = precio * cantidad;

        if (forma == 1) {
            recargo = subtotal * 0.05;
        } else {
            recargo = 0;
        }

        total = subtotal + recargo;

        System.out.println("Subtotal: Q" + subtotal);
        System.out.println("Recargo: Q" + recargo);
        System.out.println("Total: Q" + total);

        sc.close();
    }
}