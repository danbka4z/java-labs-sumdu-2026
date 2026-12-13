package net.azuleaf;

public class Jeans extends Pants {

    private final String fit;

    public Jeans(String name, int price, Size size, String color, String fit) {
        super(name, price, size, color);
        if (fit == null || fit.isBlank()) {
            throw new IllegalArgumentException("Jeans fit cannot be blank.");
        }
        this.fit = fit;
    }

    public String getFit() {
        return fit;
    }

    @Override
    public String toString() {
        return super.toString() + ", jeans fit: " + fit;
    }
}
