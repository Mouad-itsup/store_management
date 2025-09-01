package org.hbdev.models;

import lombok.*;

import java.sql.Timestamp;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
public class Order {
    @Builder.Default
    private int id = generateId();

    @NonNull
    private Integer clientId;

    @NonNull
    private Integer productId;

    @NonNull
    private int quantity;

    @NonNull
    private double totalPrice;

    private static int ORDER_NUMBER;

    public Order(int id, int clientId, int productId, int quantity) {
        this.id = id;
        this.clientId = clientId;
        this.productId = productId;
        this.quantity = quantity;
    }

    private static int generateId() {
        return ++ORDER_NUMBER;
    }
}
