package service;

import model.Bicicleta;
import repository.BicicletaRepository;
import java.sql.SQLException;
import java.util.List;

public class InventarioService {
    private BicicletaRepository repo;

    public InventarioService() throws SQLException {
        repo = new BicicletaRepository();
    }

    public void mostrarStock() throws SQLException {
        List<Bicicleta> bicicletas = repo.listarBicicletas();
        if (bicicletas.isEmpty()) {
            System.out.println("No hay bicicletas registradas.");
        } else {
            System.out.println("\n===== INVENTARIO ACTUAL =====");
            for (Bicicleta b : bicicletas) {
                System.out.println(b.getId() + " | " + b.getMarca() + " " + b.getModelo() +
                                   " | Precio: $" + b.getPrecio() +
                                   " | Stock: " + b.getCantidad());
            }
        }
    }

    public void registrarVenta(int id, int cantidad) throws SQLException {
        Bicicleta bici = repo.obtenerBicicletaPorId(id);
        if (bici == null) {
            System.out.println("No existe una bicicleta con ese ID.");
        } else if (bici.getCantidad() < cantidad) {
            System.out.println("No hay suficiente stock para la venta.");
        } else {
            repo.venderBicicleta(id, cantidad);
        }
    }

    public void registrarCompra(int id, int cantidad) throws SQLException {
        Bicicleta bici = repo.obtenerBicicletaPorId(id);
        if (bici == null) {
            System.out.println("No existe una bicicleta con ese ID.");
        } else {
            repo.comprarBicicleta(id, cantidad);
        }
    }

    public void agregarBicicleta(Bicicleta b) throws SQLException {
        repo.insertarBicicleta(b);
    }
}
