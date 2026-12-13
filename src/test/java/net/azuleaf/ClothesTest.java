package net.azuleaf;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Перевіряє, що клас Clothes відхиляє некоректні дані.
 */
class ClothesTest {

    /**
     * Перевіряє, що сетер ціни відхиляє відʼємне значення.
     */
    @Test
    void rejectsNegativePriceInSetter() {
        Clothes item = new Clothes("T-shirt", 450, Size.M, "White");

        assertThrows(IllegalArgumentException.class, () -> item.setPrice(-1));
    }

    /**
     * Перевіряє, що конструктор відхиляє порожню назву.
     */
    @Test
    void rejectsBlankNameInConstructor() {
        assertThrows(IllegalArgumentException.class, () -> new Clothes("", 450, Size.M, "White"));
    }
}
