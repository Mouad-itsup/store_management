package org.hbdev.seeders;

import net.datafaker.Faker;
import org.hbdev.daos.ClientDao;
import org.hbdev.daos.ClientDaoImpl;
import org.hbdev.daos.OrderDao;
import org.hbdev.daos.OrderDaoImpl;
import org.hbdev.daos.ProductDao;
import org.hbdev.daos.ProductDaoImpl;
import org.hbdev.models.Client;
import org.hbdev.models.Order;
import org.hbdev.models.Product;

import java.util.List;
import java.util.Locale;
import java.util.Random;

public class OrderSeeder {

    private static final Faker faker = new Faker(new Locale("fr"));
    private static final Random random = new Random();

    public static void init() {
        ClientDao clientDao = new ClientDaoImpl();
        ProductDao productDao = new ProductDaoImpl();
        OrderDao orderDao = new OrderDaoImpl();

        List<Client> clients = clientDao.findAll();
        List<Product> products = productDao.findAll();

        if (clients.isEmpty() || products.isEmpty()) {
            System.out.println("Aucun client ou produit disponible pour créer des commandes.");
            return;
        }

        for (int i = 0; i < 20; i++) {
            Client client = clients.get(random.nextInt(clients.size()));
            Product product = products.get(random.nextInt(products.size()));
            int quantity = faker.number().numberBetween(1, product.getQuantity() > 0 ? product.getQuantity() : 10);

            Order order = Order.builder()
                    .clientId(client.getId())
                    .productId(product.getId())
                    .quantity(quantity)
                    .build();

            orderDao.save(order);
            System.out.println("Commande créée : clientId=" + client.getId() + ", productId=" + product.getId() + ", quantity=" + quantity);
        }
    }
}
