package org.hbdev.daos;

import lombok.extern.slf4j.Slf4j;
import org.hbdev.models.Client;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Slf4j
public class ClientDaoImpl implements ClientDao {

    private final Connection connection;

    public ClientDaoImpl() {
        connection = DatabaseConnection.getInstance().getConnection();
        createTable();
    }


    public void createTable() {
        try (Statement stmt = connection.createStatement()) {
            stmt.execute("DROP TABLE IF EXISTS clients");
            stmt.execute(
                    "CREATE TABLE clients (" +
                            "id INT AUTO_INCREMENT PRIMARY KEY, " +
                            "name VARCHAR(100) NOT NULL, " +
                            "email VARCHAR(100), " +
                            "phone VARCHAR(20)" +
                            ")"
            );
            stmt.execute("SET FOREIGN_KEY_CHECKS=1");
            log.info("Table clients created");
        } catch (SQLException e) {
            log.error("Error creating clients table", e);
        }
    }


    @Override
    public Client save(Client client) {
        String sql = "INSERT INTO clients(name, email, phone) VALUES(?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, client.getName());
            stmt.setString(2, client.getEmail());
            stmt.setString(3, client.getPhone());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                client.setId(rs.getInt(1));
            }
            log.info("Client saved: {}", client.getName());
        } catch (SQLException e) {
            log.error("Error saving client", e);
        }
        return client;
    }


    @Override
    public Client findById(Integer id) {
        String sql = "SELECT * FROM clients WHERE id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Client(rs.getInt("id"), rs.getString("name"), rs.getString("email"), rs.getString("phone"));
            }
        } catch (SQLException e) {
            log.error("Error finding client by id", e);
        }
        return null;
    }


    @Override
    public List<Client> findAll() {
        List<Client> list = new ArrayList<>();
        String sql = "SELECT * FROM clients";
        try (Statement stmt = connection.createStatement()) {
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                list.add(new Client(rs.getInt("id"), rs.getString("name"), rs.getString("email"), rs.getString("phone")));
            }
        } catch (SQLException e) {
            log.error("Error fetching clients", e);
        }
        return list;
    }


    @Override
    public Client update(Client client) {
        String sql = "UPDATE clients SET name=?, email=?, phone=? WHERE id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, client.getName());
            stmt.setString(2, client.getEmail());
            stmt.setString(3, client.getPhone());
            stmt.setInt(4, client.getId());
            stmt.executeUpdate();
            log.info("Client updated: {}", client.getName());
        } catch (SQLException e) {
            log.error("Error updating client", e);
        }
        return client;
    }


    @Override
    public void delete(Client client) {
        String sql = "DELETE FROM clients WHERE id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, client.getId());
            stmt.executeUpdate();
            log.info("Client deleted: {}", client.getName());
        } catch (SQLException e) {
            log.error("Error deleting client", e);
        }
    }
}
