package net.azuleaf;

import java.util.Objects;

public class Clothes {

    private String name;
    private int price;
    private String size;
    private String color;

    public Clothes(String name, int price, String size, String color) {
        setName(name);
        setPrice(price);
        setSize(size);
        setColor(color);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank.");
        }
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        this.price = price;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        if (size == null || size.isBlank()) {
            throw new IllegalArgumentException("Size cannot be blank.");
        }
        this.size = size;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        if (color == null || color.isBlank()) {
            throw new IllegalArgumentException("Color cannot be blank.");
        }
        this.color = color;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", price: " + price + " UAH, size: " + size + ", color: " + color;
    }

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

    @Override
    public int hashCode() {
        return Objects.hash(name, price, size, color);
    }
}
