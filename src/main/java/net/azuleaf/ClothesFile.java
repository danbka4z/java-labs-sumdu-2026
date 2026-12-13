package net.azuleaf;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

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

    private String encodeField(String value) {
        return value.replace("%", "%25")
                .replace("\t", "%09")
                .replace("\r", "%0D")
                .replace("\n", "%0A");
    }
}
