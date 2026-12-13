package net.azuleaf;

import java.util.Objects;

/**
 * Представляє предмет одягу з назвою, ціною, розміром і кольором.
 */
public class Clothes {

    private static int count;

    private String name;
    private int price;
    private String size;
    private String color;

    /**
     * Створює предмет одягу з указаними властивостями.
     *
     * @param name назва предмета
     * @param price ціна в цілих гривнях
     * @param size розмір предмета
     * @param color колір предмета
     * @throws IllegalArgumentException якщо назва, розмір чи колір відсутні або порожні чи ціна відʼємна
     */
    public Clothes(String name, int price, String size, String color) {
        setName(name);
        setPrice(price);
        setSize(size);
        setColor(color);
        count++;
    }

    /**
     * Створює копію предмета одягу.
     *
     * @param other предмет одягу, який потрібно скопіювати
     * @throws IllegalArgumentException якщо передано null
     */
    public Clothes(Clothes other) {
        if (other == null) {
            throw new IllegalArgumentException("Clothes to copy cannot be null.");
        }
        setName(other.name);
        setPrice(other.price);
        setSize(other.size);
        setColor(other.color);
        count++;
    }

    /**
     * Повертає кількість успішно створених предметів одягу.
     *
     * @return кількість створених обʼєктів
     */
    public static int getCount() {
        return count;
    }

    /**
     * Повертає назву предмета.
     *
     * @return назва предмета
     */
    public String getName() {
        return name;
    }

    /**
     * Змінює назву предмета.
     *
     * @param name нова назва
     * @throws IllegalArgumentException якщо назва відсутня або порожня
     */
    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank.");
        }
        this.name = name;
    }

    /**
     * Повертає ціну предмета.
     *
     * @return ціна в цілих гривнях
     */
    public int getPrice() {
        return price;
    }

    /**
     * Змінює ціну предмета.
     *
     * @param price нова ціна в цілих гривнях
     * @throws IllegalArgumentException якщо ціна відʼємна
     */
    public void setPrice(int price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        this.price = price;
    }

    /**
     * Повертає розмір предмета.
     *
     * @return розмір предмета
     */
    public String getSize() {
        return size;
    }

    /**
     * Змінює розмір предмета.
     *
     * @param size новий розмір
     * @throws IllegalArgumentException якщо розмір відсутній або порожній
     */
    public void setSize(String size) {
        if (size == null || size.isBlank()) {
            throw new IllegalArgumentException("Size cannot be blank.");
        }
        this.size = size;
    }

    /**
     * Повертає колір предмета.
     *
     * @return колір предмета
     */
    public String getColor() {
        return color;
    }

    /**
     * Змінює колір предмета.
     *
     * @param color новий колір
     * @throws IllegalArgumentException якщо колір відсутній або порожній
     */
    public void setColor(String color) {
        if (color == null || color.isBlank()) {
            throw new IllegalArgumentException("Color cannot be blank.");
        }
        this.color = color;
    }

    /**
     * Формує текстовий опис предмета одягу.
     *
     * @return назва, ціна, розмір і колір у вигляді рядка
     */
    @Override
    public String toString() {
        return "Name: " + name + ", price: " + price + " UAH, size: " + size + ", color: " + color;
    }

    /**
     * Порівнює назву, ціну, розмір і колір предметів одного класу.
     *
     * @param obj обʼєкт для порівняння
     * @return {@code true}, якщо предмети рівні за цими полями
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Clothes other = (Clothes) obj;
        return price == other.price
                && Objects.equals(name, other.name)
                && Objects.equals(size, other.size)
                && Objects.equals(color, other.color);
    }

    /**
     * Обчислює хеш-код за назвою, ціною, розміром і кольором.
     *
     * @return хеш-код предмета
     */
    @Override
    public int hashCode() {
        return Objects.hash(name, price, size, color);
    }
}
