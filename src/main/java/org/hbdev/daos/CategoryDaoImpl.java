package org.hbdev.daos;

import lombok.extern.slf4j.Slf4j;
import org.hbdev.models.Category;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Slf4j
public class CategoryDaoImpl implements CategoryDao {

    private final Connection connection;

    public CategoryDaoImpl() {
        connection = DatabaseConnection.getInstance().getConnection();
        createTable();
    }


    public void createTable() {
        try (Statement stmt = connection.createStatement()) {
            stmt.execute("""
                    CREATE TABLE IF NOT EXISTS categories (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        name VARCHAR(100) NOT NULL
                    )
                    """);
            log.info("✅ Table 'categories' created");
        } catch (SQLException e) {
            log.error("❌ Error creating categories table", e);
        }
    }

    public void clearTable() {
        try (Statement stmt = connection.createStatement()) {
            stmt.executeUpdate("DELETE FROM categories");
            log.info("✅ Categories table cleared");
        } catch (SQLException e) {
            log.error("❌ Error clearing categories table", e);
        }
    }

    @Override
    public Category save(Category category) {
        String sql = "INSERT INTO categories(name) VALUES(?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, category.getName());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                category.setId(rs.getInt(1));
            }
            log.info("✅ Category saved: {}", category.getName());
        } catch (SQLException e) {
            log.error("❌ Error saving category", e);
        }
        return category;
    }

    @Override
    public Category findById(Integer id) {
        String sql = "SELECT * FROM categories WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Category(rs.getInt("id"), rs.getString("name"));
            }
        } catch (SQLException e) {
            log.error("❌ Error finding category by id", e);
        }
        return null;
    }

    @Override
    public Category findByName(String name) {
        String sql = "SELECT * FROM categories WHERE name = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, name);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Category(rs.getInt("id"), rs.getString("name"));
            }
        } catch (SQLException e) {
            log.error("❌ Error finding category by name", e);
        }
        return null;
    }

    @Override
    public List<Category> findAll() {
        List<Category> list = new ArrayList<>();
        String sql = "SELECT * FROM categories";
        try (Statement stmt = connection.createStatement()) {
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                list.add(new Category(rs.getInt("id"), rs.getString("name")));
            }
        } catch (SQLException e) {
            log.error("❌ Error fetching categories", e);
        }
        return list;
    }

    @Override
    public Category update(Category category) {
        String sql = "UPDATE categories SET name=? WHERE id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, category.getName());
            stmt.setInt(2, category.getId());
            stmt.executeUpdate();
            log.info("✅ Category updated: {}", category.getName());
        } catch (SQLException e) {
            log.error("❌ Error updating category", e);
        }
        return category;
    }

    @Override
    public void delete(Category category) {
        String sql = "DELETE FROM categories WHERE id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, category.getId());
            stmt.executeUpdate();
            log.info("✅ Category deleted: {}", category.getName());
        } catch (SQLException e) {
            log.error("❌ Error deleting category", e);
        }
    }
}
