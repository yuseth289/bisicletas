package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import db.Conexion;
import model.Bicicleta;

public class BicicletaRepository {

    public void insertarBicicleta(Bicicleta bicicleta) {
        String sql = "INSERT INTO BICICLETAS (MARCA, MODELO, PRECIO, CANTIDAD) VALUES (?, ?, ?, ?)";
        try (Connection connection = Conexion.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, bicicleta.getMarca());
            preparedStatement.setString(2, bicicleta.getModelo());
            preparedStatement.setDouble(3, bicicleta.getPrecio());
            preparedStatement.setInt(4, bicicleta.getCantidad());
            preparedStatement.executeUpdate();
            System.out.println("Bicicleta agregada correctamente: " + bicicleta.getMarca() + " " + bicicleta.getModelo());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Bicicleta obtenerBicicletaPorId(int id) {
        String sql = "SELECT * FROM BICICLETAS WHERE ID = ?";
        Bicicleta bicicleta = null;
        try (Connection connection = Conexion.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                bicicleta = new Bicicleta();
                bicicleta.setId(resultSet.getInt("ID"));
                bicicleta.setMarca(resultSet.getString("MARCA"));
                bicicleta.setModelo(resultSet.getString("MODELO"));
                bicicleta.setPrecio(resultSet.getDouble("PRECIO"));
                bicicleta.setCantidad(resultSet.getInt("CANTIDAD"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return bicicleta;
    }

    public Bicicleta obtenerBicicletaPorModelo(String modelo) {
        String sql = "SELECT * FROM BICICLETAS WHERE MODELO = ?";
        Bicicleta bicicleta = null;
        try (Connection connection = Conexion.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, modelo);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                bicicleta = new Bicicleta();
                bicicleta.setId(resultSet.getInt("ID"));
                bicicleta.setMarca(resultSet.getString("MARCA"));
                bicicleta.setModelo(resultSet.getString("MODELO"));
                bicicleta.setPrecio(resultSet.getDouble("PRECIO"));
                bicicleta.setCantidad(resultSet.getInt("CANTIDAD"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return bicicleta;
    }

    public List<Bicicleta> listarBicicletas() {
        String sql = "SELECT * FROM BICICLETAS";
        List<Bicicleta> bicicletas = new ArrayList<>();
        try (Connection connection = Conexion.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                Bicicleta b = new Bicicleta();
                b.setId(resultSet.getInt("ID"));
                b.setMarca(resultSet.getString("MARCA"));
                b.setModelo(resultSet.getString("MODELO"));
                b.setPrecio(resultSet.getDouble("PRECIO"));
                b.setCantidad(resultSet.getInt("CANTIDAD"));
                bicicletas.add(b);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return bicicletas;
    }

    public void actualizarBicicleta(Bicicleta bicicleta) {
        String sql = "UPDATE BICICLETAS SET MARCA = ?, MODELO = ?, PRECIO = ?, CANTIDAD = ? WHERE ID = ?";
        try (Connection connection = Conexion.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, bicicleta.getMarca());
            preparedStatement.setString(2, bicicleta.getModelo());
            preparedStatement.setDouble(3, bicicleta.getPrecio());
            preparedStatement.setInt(4, bicicleta.getCantidad());
            preparedStatement.setInt(5, bicicleta.getId());
            preparedStatement.executeUpdate();
            System.out.println("Bicicleta actualizada correctamente: " + bicicleta.getMarca() + " " + bicicleta.getModelo());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void eliminarBicicleta(int id) {
        String sql = "DELETE FROM BICICLETAS WHERE ID = ?";
        try (Connection connection = Conexion.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
            System.out.println("Bicicleta eliminada correctamente con ID: " + id);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void venderBicicleta(int id, int cantidadVendida) {
        String sql = "UPDATE BICICLETAS SET CANTIDAD = CANTIDAD - ? WHERE ID = ? AND CANTIDAD >= ?";
        try (Connection connection = Conexion.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, cantidadVendida);
            preparedStatement.setInt(2, id);
            preparedStatement.setInt(3, cantidadVendida);
            int filas = preparedStatement.executeUpdate();
            if (filas > 0) {
                System.out.println("Venta registrada correctamente.");
            } else {
                System.out.println("No hay suficiente stock o el ID no existe.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void comprarBicicleta(int id, int cantidadComprada) {
        String sql = "UPDATE BICICLETAS SET CANTIDAD = CANTIDAD + ? WHERE ID = ?";
        try (Connection connection = Conexion.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, cantidadComprada);
            preparedStatement.setInt(2, id);
            int filas = preparedStatement.executeUpdate();
            if (filas > 0) {
                System.out.println("Compra registrada correctamente. Stock actualizado.");
            } else {
                System.out.println("No se encontró una bicicleta con ese ID.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
