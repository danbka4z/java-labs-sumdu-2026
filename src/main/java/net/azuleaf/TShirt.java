package net.azuleaf;

public class TShirt extends Shirts {

    private final boolean hasPrint;

    public TShirt(String name, int price, Size size, String color, boolean hasPrint) {
        super(name, price, size, color);
        this.hasPrint = hasPrint;
    }

    public boolean hasPrint() {
        return hasPrint;
    }

    @Override
    public String toString() {
        return super.toString() + ", T-shirt print: " + hasPrint;
    }
}
