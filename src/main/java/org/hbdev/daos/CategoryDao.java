package org.hbdev.daos;

import org.hbdev.models.Category;


public interface CategoryDao extends CrudDao<Category, Integer> {
    Category findByName(String name);
    void clearTable();
}
