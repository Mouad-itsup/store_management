package org.hbdev.models;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
public class Client {
    @Builder.Default
    private int id = generateId();
    @NonNull
    private String name;
    private String email;
    private String phone;
    private String address;

    private static int CLIENT_NUMBER;

    public Client(int id, String name, String email, String phone) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    private static int generateId() {
        return ++CLIENT_NUMBER;
    }
}
