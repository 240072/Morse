package menus;

import DAOs.Coche;
import DAOs.Venta;
import DTOs.VentaDTO;
import services.ClientesServices;
import services.CochesServices;
import services.VentasServices;

import java.sql.SQLException;
import java.util.Scanner;

import static libs.Leer.pedirCadena;
import static libs.Leer.pedirDouble;

public class MenuVenta {
    private boolean salir = false;
    private Scanner sc = new Scanner(System.in);
    private CochesServices cochesServices = new CochesServices();
    private ClientesServices clientesServices = new ClientesServices();
    private VentasServices ventasServices = new VentasServices();
    private VentaDTO ventaDTO = new VentaDTO();
    private Coche coche = new Coche();

    public void muestraMenu() {
        String opcion;
        do {
            System.out.println("Introduce los datos del cliente o 0 para Salir:");
            System.out.println("1. Introduce el nombre del cliente");
            System.out.println("2. Introduce el coche vendido");
            System.out.println("3. Introduce el precio final del coche");
            System.out.println("4. Hacer la inserción");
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
                String nombreCliente = pedirCadena ("Introduce el nombre: ");
                Integer idCliente = clientesServices.clienteByName(nombreCliente);
                if (clientesServices.clienteByName(nombreCliente) == 0) {
                    System.out.println("El nombre del cliente no existe");
                } else {
                    System.out.println("Cliente ok con id: "+ idCliente);
                    ventaDTO.setIdCliente(idCliente);
                }
            }
            case "2" -> {
                String modeloCoche = pedirCadena("Introduce el modelo del coche:");
                Integer idCoche = cochesServices.cocheByModel(modeloCoche);
                if (idCoche == 0) {
                    System.out.println("El modelo coche no existe");
                }else{
                    if(coche.isDisponible(coche.getIdCoche())==1) {
                        System.out.println("Coche ok con id: " + idCoche);
                    ventaDTO.setIdCoche(idCoche);
                    }
                }
            }
            case "3" -> {
                Double precio = pedirDouble("Introduce el precio final del coche:");
                ventaDTO.setPrecio(precio);
            }
            case "4" -> {
                Venta venta = new Venta();
                try {
                    ventasServices.insertarNuevaVenta(venta);
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }

            }
            default -> System.out.println("Opción incorrecta");
        }
    }
}