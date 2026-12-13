package net.azuleaf;

public class Shirts extends Clothes {

    public Shirts(String name, int price, Size size, String color) {
        super(name, price, size, color);
    }

    @Override
    public String toString() {
        return "Shirts - " + super.toString();
    }
}
