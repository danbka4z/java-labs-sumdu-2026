package net.azuleaf;

public class Pants extends Clothes {

    public Pants(String name, int price, Size size, String color) {
        super(name, price, size, color);
    }

    @Override
    public String toString() {
        return "Pants - " + super.toString();
    }
}
