package org.hbdev.daos;

import lombok.extern.slf4j.Slf4j;
import org.hbdev.models.Product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Slf4j
public class ProductDaoImpl implements ProductDao {
    private final Connection connection;

    public ProductDaoImpl() {
        connection = DatabaseConnection.getInstance().getConnection();
        createTable();
    }

    public void createTable() {
        try (Statement stmt = connection.createStatement()) {
            stmt.execute("DROP TABLE IF EXISTS products");
            stmt.execute(
                    "CREATE TABLE products (" +
                            "id INT AUTO_INCREMENT PRIMARY KEY, " +
                            "name VARCHAR(100) NOT NULL, " +
                            "description TEXT, " +
                            "price DOUBLE NOT NULL, " +
                            "quantity INT NOT NULL, " +
                            "category_id INT, " +
                            "FOREIGN KEY (category_id) REFERENCES categories(id) ON DELETE SET NULL" +
                            ")"
            );
            log.info("✅ Table 'products' created successfully");
        } catch (SQLException e) {
            log.error("❌ Error creating table products", e);
        }
    }

    @Override
    public List<Product> findAll() {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM products";
        try (Statement stmt = connection.createStatement()) {
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                products.add(Product.builder()
                        .id(rs.getInt("id"))
                        .name(rs.getString("name"))
                        .description(rs.getString("description"))
                        .price(rs.getInt("price"))
                        .quantity(rs.getInt("quantity"))
                        .categoryId(rs.getInt("category_id"))
                        .build());
            }
        } catch (SQLException e) {
            log.error("Error fetching products", e);
        }
        return products;
    }


    @Override
    public Product findById(Integer id) {
        String sql = "SELECT * FROM products WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getDouble("price"),
                        rs.getInt("quantity"),
                        rs.getInt("category_id")
                );
            }
        } catch (SQLException e) {
            log.error("❌ Error finding product by id", e);
        }
        return null;
    }

    @Override
    public Product save(Product product) {
        String sql = "INSERT INTO products(name, description, price, quantity, category_id) VALUES(?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, product.getName());
            stmt.setString(2, product.getDescription());
            stmt.setDouble(3, product.getPrice());
            stmt.setInt(4, product.getQuantity());
            if (product.getCategoryId() != null) {
                stmt.setInt(5, product.getCategoryId());
            } else {
                stmt.setNull(5, Types.INTEGER);
            }
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                product.setId(rs.getInt(1));
            }
            log.info("✅ Product saved: {}", product.getName());
        } catch (SQLException e) {
            log.error("❌ Error saving product", e);
        }
        return product;
    }

    @Override
    public Product update(Product product) {
        String sql = "UPDATE products SET name=?, description=?, price=?, quantity=?, category_id=? WHERE id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, product.getName());
            stmt.setString(2, product.getDescription());
            stmt.setDouble(3, product.getPrice());
            stmt.setInt(4, product.getQuantity());
            if (product.getCategoryId() != null) {
                stmt.setInt(5, product.getCategoryId());
            } else {
                stmt.setNull(5, Types.INTEGER);
            }
            stmt.setInt(6, product.getId());
            stmt.executeUpdate();
            log.info("✅ Product updated: {}", product.getName());
        } catch (SQLException e) {
            log.error("❌ Error updating product", e);
        }
        return product;
    }

    @Override
    public void delete(Product product) {
        String sql = "DELETE FROM products WHERE id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, product.getId());
            stmt.executeUpdate();
            log.info("✅ Product deleted: {}", product.getName());
        } catch (SQLException e) {
            log.error("❌ Error deleting product", e);
        }
    }

    @Override
    public Product findBySku(String sku) {
        // A implementer selon le champ SKU dans Product
        return null;
    }

    @Override
    public List<Product> findInStockProducts() {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM products WHERE quantity > 0";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                products.add(new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getDouble("price"),
                        rs.getInt("quantity"),
                        rs.getInt("category_id")
                ));
            }
        } catch (SQLException e) {
            log.error("❌ Error fetching in-stock products", e);
        }
        return products;
    }
}
