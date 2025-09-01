package org.hbdev.seeders;

import net.datafaker.Faker;
import org.hbdev.daos.CategoryDao;
import org.hbdev.daos.CategoryDaoImpl;
import org.hbdev.models.Category;
import org.hbdev.models.Product;
import org.hbdev.daos.ProductDao;
import org.hbdev.daos.ProductDaoImpl;

import java.util.List;
import java.util.Locale;

public class ProductSeeder {
    private static final Faker faker = new Faker(new Locale("fr"));

    public static void init() {
        ProductDao dao = new ProductDaoImpl();
        CategoryDao categoryDao = new CategoryDaoImpl();
        List<Category> categories = categoryDao.findAll();
        for (int i = 0; i < 30; i++) {
            Product product = Product.builder()
                    .name(faker.commerce().productName())
                    .description(faker.lorem().sentence())
                    .price(faker.number().numberBetween(50, 5000))
                    .quantity(faker.number().numberBetween(10, 100))
                    .categoryId(categories.get(faker.number().numberBetween(0, categories.size())).getId())
                    .build();

            dao.save(product); 
            System.out.println("Inserted: " + product.getName());
        }
    }
}
