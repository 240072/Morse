package menus;

import services.ClientesServices;
import services.CochesServices;
import services.VentasServices;

import java.nio.file.Path;
import java.util.Scanner;

import static libs.UserData.pedirRuta;

public class MenuPrincipal {
    private boolean salir = false;
    private Scanner sc = new Scanner(System.in);

    public void muestraMenu() {
        String opcion;
        do {
            System.out.println("Elige una opcion:");
            System.out.println("1. Leer coches desde csv.");
            System.out.println("2. Leer clientes desde csv");
            System.out.println("3. Leer ventas desde csv");
            System.out.println("4. Insertar nueva venta");
            System.out.println("5. Eliminar una venta");
            System.out.println("0. Salir");
            opcion = this.pideOpcion();
            this.procesaOpcion(opcion);
        } while (!salir);
    }

    private String pideOpcion() {
        return this.sc.nextLine();
    }

    private void procesaOpcion(String opcion) {
        switch (opcion) {
            case "0" -> salir = true;
            case "1" -> {
                CochesServices cochesServices = new CochesServices();
                Path p = pedirRuta("Introduce la ruta del archivo csv");
                System.out.println(cochesServices.insertarCocheService(p));
            }
            case "2" -> {
                ClientesServices clientesServices = new ClientesServices();
                Path p = pedirRuta("Introduce la ruta del archivo csv:");
                System.out.println(clientesServices.insertarClienteService(p));
            }
            case "3" -> {
                VentasServices ventasServices = new VentasServices();
                Path p = pedirRuta("Introduce la ruta del archivo csv:");
                System.out.println(ventasServices.insertarVentaService(p));
            }
            case "4" -> {
                MenuVenta menuVenta = new MenuVenta();
                menuVenta.muestraMenu();
            }case "5" -> {
                VentasServices ventasServices = new VentasServices();
                //Integer idVenta = Leer.pedirInteger();
                System.out.println("Introduce el id de la venta que quiere eliminar: ");
            }
            default -> System.out.println("Opción incorrecta");
        }
    }
}