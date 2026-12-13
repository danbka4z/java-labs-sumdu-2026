package net.azuleaf;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ClothesFile {

    private final Path path;

    public ClothesFile(Path path) {
        this.path = path;
    }

    public void save(ArrayList<Clothes> items) throws IOException {
        ArrayList<String> lines = new ArrayList<>();
        for (Clothes item : items) {
            String line = item.getClass().getSimpleName()
                    + "\t" + encodeField(item.getName())
                    + "\t" + item.getPrice()
                    + "\t" + item.getSize()
                    + "\t" + encodeField(item.getColor());

            if (item instanceof Jeans) {
                Jeans jeans = (Jeans) item;
                line += "\t" + encodeField(jeans.getFit());
            } else if (item instanceof TShirt) {
                TShirt shirt = (TShirt) item;
                line += "\t" + shirt.hasPrint();
            }
            lines.add(line);
        }
        Files.write(path, lines);
    }

    public ArrayList<Clothes> load() throws IOException {
        ArrayList<Clothes> items = new ArrayList<>();
        List<String> lines;
        try {
            lines = Files.readAllLines(path);
        } catch (NoSuchFileException e) {
            return items;
        }

        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            if (line.isBlank()) {
                continue;
            }
            try {
                items.add(readItem(line));
            } catch (IllegalArgumentException e) {
                System.err.println("Skipping line " + (i + 1) + ": " + e.getMessage());
            }
        }
        return items;
    }

    private Clothes readItem(String line) {
        String[] fields = line.split("\t", -1);
        String type = fields[0];
        int expectedFields = 5;
        if (type.equals("Jeans") || type.equals("TShirt")) {
            expectedFields = 6;
        }
        if (fields.length != expectedFields) {
            throw new IllegalArgumentException("Expected " + expectedFields + " fields.");
        }

        String name = decodeField(fields[1]);
        int price = Integer.parseInt(fields[2]);
        Size size = Size.valueOf(fields[3]);
        String color = decodeField(fields[4]);

        switch (type) {
            case "Clothes":
                return new Clothes(name, price, size, color);
            case "Pants":
                return new Pants(name, price, size, color);
            case "Shirts":
                return new Shirts(name, price, size, color);
            case "Jeans":
                return new Jeans(name, price, size, color, decodeField(fields[5]));
            case "TShirt":
                if (!fields[5].equals("true") && !fields[5].equals("false")) {
                    throw new IllegalArgumentException("T-shirt print must be true or false.");
                }
                return new TShirt(name, price, size, color, fields[5].equals("true"));
            default:
                throw new IllegalArgumentException("Unknown clothing type: " + type);
        }
    }

    private String encodeField(String value) {
        return value.replace("%", "%25")
                .replace("\t", "%09")
                .replace("\r", "%0D")
                .replace("\n", "%0A");
    }

    private String decodeField(String value) {
        return value.replace("%09", "\t")
                .replace("%0D", "\r")
                .replace("%0A", "\n")
                .replace("%25", "%");
    }
}
