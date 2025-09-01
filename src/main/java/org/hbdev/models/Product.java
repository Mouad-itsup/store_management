package org.hbdev.models;

import lombok.*;

@Data

@Builder //PatternDesign
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
public class Product {
    @Builder.Default
    private int id = generateId(); //Automatically generated
    @NonNull
    private String name;
    private String description;
    @NonNull
    private int price;
    @NonNull
    private int quantity;
    private String sku;
    private Integer categoryId;


    private static int PRODUCT_NUMBER;

    public Product(int id, String name, String description, double price, int quantity, int categoryId) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.quantity = quantity;
        this.categoryId = categoryId;
    }


    private static int generateId() {
        return ++PRODUCT_NUMBER;
    }

}
