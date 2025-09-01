package org.hbdev;

import org.hbdev.daos.DatabaseConnection;
import org.hbdev.seeders.CategorySeeder;
import org.hbdev.seeders.ClientSeeder;
import org.hbdev.seeders.OrderSeeder;
import org.hbdev.seeders.ProductSeeder;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {

        DatabaseConnection.getInstance();

        CategorySeeder.init();

        ProductSeeder.init();

        ClientSeeder.init();

        OrderSeeder.init();

        System.out.println("✅ Fake products inserted into MySQL.");
        System.out.println("Press any button to exit...");
        System.in.read();


        DatabaseConnection.closeConnection();
        System.out.println("MySQL connection closed.");
    }
}
