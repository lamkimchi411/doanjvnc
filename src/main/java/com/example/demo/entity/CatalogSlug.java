package com.example.demo.entity;

import java.text.Normalizer;
import java.util.Locale;
import java.util.Objects;

final class CatalogSlug {
    private CatalogSlug() {}

    static String from(Long id, String name) {
        String words = Normalizer.normalize(Objects.toString(name, ""), Normalizer.Form.NFD)
                .toLowerCase(Locale.ROOT).replace('đ', 'd')
                .replaceAll("\\p{M}+", "").replaceAll("[^a-z0-9]+", "-")
                .replaceAll("^-|-$", "");
        return id + "-" + (words.isEmpty() ? "muc" : words);
    }
}
