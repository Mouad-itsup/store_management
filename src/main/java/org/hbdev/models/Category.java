package org.hbdev.models;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
public class Category {
    @Builder.Default
    private int id = generateId();
    @NonNull
    private String name;

    private static int CATEGORY_NUMBER;

    private static int generateId() {
        return ++CATEGORY_NUMBER;
    }
}
