package net.azuleaf;

import java.util.ArrayList;

/**
 * Зберігає предмети одягу, створені поза гардеробом.
 */
public class Wardrobe {

    private final ArrayList<Clothes> items;

    /**
     * Створює порожній гардероб.
     */
    public Wardrobe() {
        items = new ArrayList<>();
    }

    /**
     * Додає наявний предмет одягу.
     *
     * @param item предмет одягу
     * @throws IllegalArgumentException якщо предмет відсутній
     */
    public void add(Clothes item) {
        if (item == null) {
            throw new IllegalArgumentException("Clothes cannot be null.");
        }
        items.add(item);
    }

    /**
     * Повертає кількість предметів у гардеробі.
     *
     * @return кількість предметів
     */
    public int size() {
        return items.size();
    }

    /**
     * Повертає предмет за індексом.
     *
     * @param index індекс предмета
     * @return предмет одягу
     * @throws IndexOutOfBoundsException якщо індекс виходить за межі гардероба
     */
    public Clothes get(int index) {
        return items.get(index);
    }
}
