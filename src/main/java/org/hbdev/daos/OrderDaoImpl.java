package org.hbdev.daos;

import lombok.extern.slf4j.Slf4j;
import org.hbdev.models.Order;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Slf4j
public class OrderDaoImpl implements OrderDao {

    private final Connection connection;

    public OrderDaoImpl() {
        connection = DatabaseConnection.getInstance().getConnection();
        createTable();
    }


    public void createTable() {
        try (Statement stmt = connection.createStatement()) {
            stmt.execute("SET FOREIGN_KEY_CHECKS=0");
            stmt.execute("DROP TABLE IF EXISTS orders");
            stmt.execute("""
                    CREATE TABLE orders (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        client_id INT NOT NULL,
                        product_id INT NOT NULL,
                        quantity INT NOT NULL,
                        FOREIGN KEY (client_id) REFERENCES clients(id) ON DELETE CASCADE,
                        FOREIGN KEY (product_id) REFERENCES products(id) ON DELETE CASCADE
                    )
                    """);
            stmt.execute("SET FOREIGN_KEY_CHECKS=1");
            log.info("✅ Table 'orders' created");
        } catch (SQLException e) {
            log.error("❌ Error creating orders table", e);
        }
    }

    @Override
    public Order save(Order order) {
        String sql = "INSERT INTO orders(client_id, product_id, quantity) VALUES(?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, order.getClientId());
            stmt.setInt(2, order.getProductId());
            stmt.setInt(3, order.getQuantity());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                order.setId(rs.getInt(1));
            }
            log.info("✅ Order saved: id {}", order.getId());
        } catch (SQLException e) {
            log.error("❌ Error saving order", e);
        }
        return order;
    }

    @Override
    public Order findById(Integer id) {
        String sql = "SELECT * FROM orders WHERE id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Order(
                        rs.getInt("id"),
                        rs.getInt("client_id"),
                        rs.getInt("product_id"),
                        rs.getInt("quantity")
                );
            }
        } catch (SQLException e) {
            log.error("❌ Error finding order by id", e);
        }
        return null;
    }

    @Override
    public List<Order> findAll() {
        List<Order> orders = new ArrayList<>();
        String sql = "SELECT * FROM orders";
        try (Statement stmt = connection.createStatement()) {
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                orders.add(new Order(
                        rs.getInt("id"),
                        rs.getInt("client_id"),
                        rs.getInt("product_id"),
                        rs.getInt("quantity")
                ));
            }
        } catch (SQLException e) {
            log.error("❌ Error fetching orders", e);
        }
        return orders;
    }

    @Override
    public Order update(Order order) {
        String sql = "UPDATE orders SET client_id=?, product_id=?, quantity=? WHERE id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, order.getClientId());
            stmt.setInt(2, order.getProductId());
            stmt.setInt(3, order.getQuantity());
            stmt.setInt(4, order.getId());
            stmt.executeUpdate();
            log.info("✅ Order updated: id {}", order.getId());
        } catch (SQLException e) {
            log.error("❌ Error updating order", e);
        }
        return order;
    }

    @Override
    public void delete(Order order) {
        String sql = "DELETE FROM orders WHERE id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, order.getId());
            stmt.executeUpdate();
            log.info("✅ Order deleted: id {}", order.getId());
        } catch (SQLException e) {
            log.error("❌ Error deleting order", e);
        }
    }

    @Override
    public List<Order> findByClientId(Integer clientId) {
        List<Order> orders = new ArrayList<>();
        String sql = "SELECT * FROM orders WHERE client_id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, clientId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                orders.add(new Order(
                        rs.getInt("id"),
                        rs.getInt("client_id"),
                        rs.getInt("product_id"),
                        rs.getInt("quantity")
                ));
            }
        } catch (SQLException e) {
            log.error("❌ Error fetching orders by clientId", e);
        }
        return orders;
    }

    @Override
    public List<Order> findByProductId(Integer productId) {
        List<Order> orders = new ArrayList<>();
        String sql = "SELECT * FROM orders WHERE product_id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, productId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                orders.add(new Order(
                        rs.getInt("id"),
                        rs.getInt("client_id"),
                        rs.getInt("product_id"),
                        rs.getInt("quantity")
                ));
            }
        } catch (SQLException e) {
            log.error("❌ Error fetching orders by productId", e);
        }
        return orders;
    }
}
