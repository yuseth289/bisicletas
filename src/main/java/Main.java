import java.util.List;
import java.util.Scanner;

import model.Bicicleta;
import repository.BicicletaRepository;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BicicletaRepository bicicletaRepository = new BicicletaRepository();

        while (true) {
            System.out.println("\n===== CRUD DE BICICLETAS =====");
            System.out.println("1. Insertar bicicleta nueva");
            System.out.println("2. Listar bicicletas");
            System.out.println("3. Buscar bicicleta por ID");
            System.out.println("4. Actualizar bicicleta");
            System.out.println("5. Eliminar bicicleta");
            System.out.println("6. Registrar venta (restar stock)");
            System.out.println("7. Registrar compra (aumentar stock)");
            System.out.println("8. Buscar bicicleta por modelo");
            System.out.println("9. Salir");
            System.out.print("Seleccione una opción: ");
            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Ingrese la marca: ");
                    String marca = scanner.nextLine();
                    System.out.print("Ingrese el modelo: ");
                    String modelo = scanner.nextLine();
                    System.out.print("Ingrese el precio: ");
                    double precio = scanner.nextDouble();
                    System.out.print("Ingrese la cantidad: ");
                    int cantidad = scanner.nextInt();
                    scanner.nextLine();

                    Bicicleta nueva = new Bicicleta(marca, modelo, precio, cantidad);
                    bicicletaRepository.insertarBicicleta(nueva);
                    break;

                case 2:
                    List<Bicicleta> lista = bicicletaRepository.listarBicicletas();
                    if (lista.isEmpty()) {
                        System.out.println("No hay bicicletas registradas.");
                    } else {
                        lista.forEach(b ->
                            System.out.println(b.getId() + " - " + b.getMarca() + " " + b.getModelo() +
                                " | Precio: $" + b.getPrecio() + " | Stock: " + b.getCantidad())
                        );
                    }
                    break;

                case 3:
                    System.out.print("Ingrese el ID de la bicicleta: ");
                    int idBuscar = scanner.nextInt();
                    scanner.nextLine();

                    Bicicleta encontrada = bicicletaRepository.obtenerBicicletaPorId(idBuscar);
                    if (encontrada != null) {
                        System.out.println("Bicicleta encontrada:");
                        System.out.println(encontrada.getId() + " - " + encontrada.getMarca() + " " +
                                           encontrada.getModelo() + " | Precio: $" + encontrada.getPrecio() +
                                           " | Stock: " + encontrada.getCantidad());
                    } else {
                        System.out.println("Bicicleta no encontrada.");
                    }
                    break;

                case 4:
                    System.out.print("Ingrese el ID de la bicicleta a actualizar: ");
                    int idActualizar = scanner.nextInt();
                    scanner.nextLine();

                    Bicicleta biciActualizar = bicicletaRepository.obtenerBicicletaPorId(idActualizar);
                    if (biciActualizar == null) {
                        System.out.println("Bicicleta no encontrada.");
                        break;
                    }

                    System.out.print("Nueva marca: ");
                    String nuevaMarca = scanner.nextLine();
                    System.out.print("Nuevo modelo: ");
                    String nuevoModelo = scanner.nextLine();
                    System.out.print("Nuevo precio: ");
                    double nuevoPrecio = scanner.nextDouble();
                    System.out.print("Nueva cantidad: ");
                    int nuevaCantidad = scanner.nextInt();
                    scanner.nextLine();

                    biciActualizar.setMarca(nuevaMarca);
                    biciActualizar.setModelo(nuevoModelo);
                    biciActualizar.setPrecio(nuevoPrecio);
                    biciActualizar.setCantidad(nuevaCantidad);

                    bicicletaRepository.actualizarBicicleta(biciActualizar);
                    break;

                case 5:
                    System.out.print("Ingrese el ID de la bicicleta a eliminar: ");
                    int idEliminar = scanner.nextInt();
                    scanner.nextLine();

                    bicicletaRepository.eliminarBicicleta(idEliminar);
                    break;

                case 6:
                    System.out.print("Ingrese el ID de la bicicleta vendida: ");
                    int idVenta = scanner.nextInt();
                    System.out.print("Ingrese la cantidad vendida: ");
                    int cantidadVendida = scanner.nextInt();
                    scanner.nextLine();

                    bicicletaRepository.venderBicicleta(idVenta, cantidadVendida);
                    break;

                case 7:
                    System.out.print("Ingrese el ID de la bicicleta comprada: ");
                    int idCompra = scanner.nextInt();
                    System.out.print("Ingrese la cantidad comprada: ");
                    int cantidadCompra = scanner.nextInt();
                    scanner.nextLine();

                    bicicletaRepository.comprarBicicleta(idCompra, cantidadCompra);
                    break;

                case 8:
                    System.out.print("Ingrese el modelo de la bicicleta: ");
                    String modeloBuscar = scanner.nextLine();

                    Bicicleta biciEncontrada = bicicletaRepository.obtenerBicicletaPorModelo(modeloBuscar);
                    if (biciEncontrada != null) {
                        System.out.println("Bicicleta encontrada:");
                        System.out.println(biciEncontrada.getId() + " - " + biciEncontrada.getMarca() + " " +
                                           biciEncontrada.getModelo() + " | Precio: $" + biciEncontrada.getPrecio() +
                                           " | Stock: " + biciEncontrada.getCantidad());
                    } else {
                        System.out.println("No se encontró ninguna bicicleta con ese modelo.");
                    }
                    break;

                case 9:
                    System.out.println("Saliendo del programa...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Opción inválida.");
            }
        }
    }
}
