package org.hbdev.seeders;

import net.datafaker.Faker;
import org.hbdev.daos.ClientDao;
import org.hbdev.daos.ClientDaoImpl;
import org.hbdev.models.Client;

import java.util.List;
import java.util.Locale;

public class ClientSeeder {
    private static final Faker faker = new Faker(new Locale("fr"));

    public static void init() {
        ClientDao clientDao = new ClientDaoImpl();
        List<Client> existingClients = clientDao.findAll();

        if (!existingClients.isEmpty()) {
            System.out.println("✅ Les clients existent déjà, aucun ajout nécessaire.");
            return;
        }

        for (int i = 0; i < 10; i++) {
            Client client = Client.builder()
                    .name(faker.name().fullName())
                    .email(faker.internet().emailAddress())
                    .phone(faker.phoneNumber().cellPhone())
                    .address(faker.address().fullAddress())
                    .build();

            clientDao.save(client);
            System.out.println("Inserted client: " + client.getName());
        }
    }
}
