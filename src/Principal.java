import java.util.Collection;
import java.util.Collections;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingresa el limite de tu tarjeta:");
        double limite = scanner.nextDouble();
        TarjetaDeCredito tarjeta = new TarjetaDeCredito(limite);

        int salir = 1;

        while (salir != 0){
            System.out.println("Ingresa el nombre del producto:");
            String producto = scanner.nextLine();

            System.out.println("Ingresa el precio de tu producto:");
            int precio = scanner.nextInt();

            Compra compra = new Compra(producto, precio);
            boolean compraRealizada = tarjeta.lanzarCompra(compra);

            if (compraRealizada){
                System.out.println("Compra realizada!");
                System.out.println("Escriba 0 para salir o 1 para continuar");
                salir = scanner.nextInt();
            } else {
                System.out.println("Saldo insuficiente!");
                salir = 0;
            }
        }
        System.out.println("******************");
        System.out.println("COMPRAS REALIZADAS:\n");
        Collections.sort(tarjeta.getListaDeCompras());
        for (Compra compra : tarjeta.getListaDeCompras()){
            System.out.println(compra.getProducto() + " - " + compra.getPrecio());
        }
        System.out.println("\n****************");
        System.out.println("\nSaldo de la tarjeta: "+ tarjeta.getSaldo());

    }
}
