package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import db.conexion;
import model.Bicicleta;


public class BicicletaRepository {

    // === INSERTAR ===
    public void insertBicicleta(Bicicleta bicicleta) {
        String sql = "INSERT INTO bicicleta (name, type, brand, color, model, price, stock) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection connection = conexion.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1, bicicleta.getName());
            ps.setString(2, bicicleta.getType());
            ps.setString(3, bicicleta.getBrand());
            ps.setString(4, bicicleta.getColor());
            ps.setString(5, bicicleta.getModel());
            ps.setLong(6, bicicleta.getPrice());
            ps.setLong(7, bicicleta.getStock());

            ps.executeUpdate();
            ps.close();
            connection.close();

            JOptionPane.showMessageDialog(null, "Bicicleta insertada correctamente");
        } catch (Exception e) {
            System.out.println(" Error al insertar bicicleta: " + e.getMessage());
        }
    }

    // === MOSTRAR ===
    public List<Bicicleta> mostrarBicicletas() {
        List<Bicicleta> lista = new ArrayList<>();
        String sql = "SELECT * FROM bicicleta";

        try (
            Connection connection = conexion.getConnection();
            Statement statement = connection.createStatement();
            ResultSet rs = statement.executeQuery(sql);
        ) {
            while (rs.next()) {
                Bicicleta bicicleta = new Bicicleta(
                    rs.getLong("id_bicicleta"),
                    rs.getString("name"),
                    rs.getString("type"),
                    rs.getString("brand"),
                    rs.getString("color"),
                    rs.getString("model"),
                    rs.getLong("price"),
                    rs.getLong("stock")
                );
                lista.add(bicicleta);
            }
           
        } catch (Exception e) {
            System.out.println("Error al obtener usuarios" + e);
        }
        return lista;
    }

    // === ACTUALIZAR ===
    public void actualizarBicicleta(Bicicleta bicicleta) {
        String sql = "UPDATE bicicleta SET name = ?, type = ?, brand = ?, color = ?, model = ?, price = ?, stock = ? WHERE id_bicicleta = ?";

        try (  
            Connection connection = conexion.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
        ) {
            ps.setString(1, bicicleta.getName());
            ps.setString(2, bicicleta.getType());
            ps.setString(3, bicicleta.getBrand());
            ps.setString(4, bicicleta.getColor());
            ps.setString(5, bicicleta.getModel());
            ps.setLong(6, bicicleta.getPrice());
            ps.setLong(7, bicicleta.getStock());
            ps.setLong(8, bicicleta.getId_bicicleta());

            int files = ps.executeUpdate();

            
            if (files > 0) {
                JOptionPane.showMessageDialog(null, "Bicicleta actualizada correctamente");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontro la biciceta para actualizar");
            }

        } catch (SQLException e) {
            System.out.println("Error al actualizar la bicicleta" + e.getMessage());
        }
    }

    // === ELIMINAR ===
    public void eliminarBicicleta(Long id_bicicleta) {
        String sql = "DELETE FROM bicicleta WHERE id_bicicleta = ?";

        try (
            Connection connection = conexion.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
        ) {
            ps.setLong(1, id_bicicleta);
            int files = ps.executeUpdate();

            if (files > 0) {
               JOptionPane.showMessageDialog(null,"Bicicleta eliminada correctamente");
            } else {
               JOptionPane.showMessageDialog(null, "No se encontro la bicicleta");
            }

        } catch (SQLException e) {
           JOptionPane.showMessageDialog(null, "Error al eliminar la bicicleta" + e.getMessage());
        }
    }

    // === COMPRAR ===
    public void comprarBicicleta(Long id, Long cantidad) {
        String sql = "SELECT stock FROM bicicleta WHERE id_bicicleta = ?";
        String sql1 = "UPDATE bicicleta SET stock = ? WHERE id_bicicleta = ?";
        String sql2 = "DELETE FROM bicicleta WHERE id_bicicleta = ?";

        try (
            Connection connection = conexion.getConnection();
            PreparedStatement psSelect = connection.prepareStatement(sql);
            PreparedStatement psUpdate = connection.prepareStatement(sql1);
            PreparedStatement psDelete = connection.prepareStatement(sql2);
        ) {
            // Primero hacemos una consulta para saber si tenemos stock
            psSelect.setLong(1, id);
            ResultSet rs = psSelect.executeQuery();

            if (rs.next()) {
                Long stockActual = rs.getLong("stock");

                if (stockActual <= 0) {
                    JOptionPane.showMessageDialog(null, "No hay stock disponible");
                    return;
                }

                if (cantidad > stockActual) {
                    JOptionPane.showMessageDialog(null, "Solo hay " + stockActual + " bicicletas disponibles");
                    return;
                }

                Long nuevoStock = stockActual - cantidad;

                // Realizamos el actualizar 
                if (nuevoStock > 0) {
                    psUpdate.setLong(1, nuevoStock);
                    psUpdate.setLong(2, id);
                    psUpdate.executeUpdate();
                    JOptionPane.showMessageDialog(null, "Compra exitosa. Nuevo stock: " + nuevoStock);
                } else {
                    psDelete.setLong(1, id);
                    psDelete.executeUpdate();
                    JOptionPane.showMessageDialog(null, "Se eliminó la bicicleta del inventario porque se agotó el stock");
                }

            } else {
                JOptionPane.showMessageDialog(null, "No se encontró ninguna bicicleta con ese ID");
            }

        } catch (SQLException e) {
            System.out.println("No se pudo realizar la compra: " + e.getMessage());
        }
    }
}
