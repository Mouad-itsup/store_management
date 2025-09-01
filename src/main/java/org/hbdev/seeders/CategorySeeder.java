package org.hbdev.seeders;

import net.datafaker.Faker;
import org.hbdev.daos.CategoryDao;
import org.hbdev.daos.CategoryDaoImpl;
import org.hbdev.models.Category;

import java.util.List;
import java.util.Locale;

public class CategorySeeder {
    private static final Faker faker = new Faker(new Locale("fr"));

    public static void init() {
        CategoryDao categoryDao = new CategoryDaoImpl();
        List<Category> existingCategories = categoryDao.findAll();

        if (!existingCategories.isEmpty()) {
            System.out.println("✅ Les categories existent deja, aucun ajout necessaire.");
            return;
        }

        for (int i = 0; i < 5; i++) {
            Category category = new Category();
            category.setName(faker.commerce().department());
            categoryDao.save(category);
            System.out.println("Inserted Category: " + category.getName());
        }
    }
}
