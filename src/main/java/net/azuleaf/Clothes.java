package net.azuleaf;

import java.util.Objects;

public class Clothes {

    private String name;
    private int price;
    private String size;

    public Clothes(String name, int price, String size) {
        this.name = name;
        this.price = price;
        this.size = size;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", price: " + price + " UAH, size: " + size;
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
                && Objects.equals(size, other.size);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, price, size);
    }
}
