package net.azuleaf;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Запускає консольне меню для роботи з одягом.
 */
public class Driver {

    /**
     * Завантажує одяг, запускає меню й зберігає список після виходу.
     *
     * @param args аргументи командного рядка
     */
    public static void main(String[] args) {
        ClothesFile file = new ClothesFile(Path.of("input.txt"));
        ArrayList<Clothes> items;
        try {
            items = file.load();
        } catch (IOException e) {
            System.err.println("Could not read input.txt: " + e.getMessage());
            return;
        }

        System.out.println("Clothes wardrobe");

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("1. Add clothes");
                System.out.println("2. Show all clothes");
                System.out.println("3. Exit");
                System.out.print("Choose an option: ");

                if (!scanner.hasNextLine()) {
                    break;
                }
                String option = scanner.nextLine().strip();

                if (option.equals("1")) {
                    addClothes(scanner, items);
                } else if (option.equals("2")) {
                    if (items.isEmpty()) {
                        System.out.println("No clothes added yet.");
                    } else {
                        for (Clothes item : items) {
                            System.out.println(item.toString());
                        }
                    }
                } else if (option.equals("3")) {
                    break;
                } else {
                    System.out.println("Choose an option from 1 to 3.");
                }

                System.out.println();
            }
        } catch (NoSuchElementException e) {
            System.out.println("Input closed.");
        }

        try {
            file.save(items);
        } catch (IOException e) {
            System.err.println("Could not save input.txt: " + e.getMessage());
        }
    }

    private static void addClothes(Scanner scanner, ArrayList<Clothes> items) {
        System.out.println("1. Clothes");
        System.out.println("2. Pants");
        System.out.println("3. Shirts");
        System.out.println("4. Jeans");
        System.out.println("5. T-shirt");
        System.out.println("0. Back");
        System.out.print("Choose a clothing type: ");

        String type = scanner.nextLine().strip();
        if (type.equals("0")) {
            return;
        }
        if (!type.equals("1") && !type.equals("2") && !type.equals("3")
                && !type.equals("4") && !type.equals("5")) {
            System.out.println("Choose a clothing type from 0 to 5.");
            return;
        }

        try {
            Clothes item = readClothes(scanner, type);
            items.add(item);
            System.out.println("Clothes added.");
        } catch (NumberFormatException e) {
            System.out.println("Enter a whole number for the price.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Зчитує поля з консолі й створює предмет одягу.
     *
     * @param scanner джерело введення
     * @param type пункт підменю для створення одягу
     * @return створений предмет одягу
     * @throws IllegalArgumentException якщо введені дані некоректні
     */
    private static Clothes readClothes(Scanner scanner, String type) {
        System.out.print("Name: ");
        String name = scanner.nextLine().strip();

        System.out.print("Price in UAH: ");
        int price = Integer.parseInt(scanner.nextLine().strip());

        System.out.print("Size (XS, S, M, L, XL): ");
        Size size;
        try {
            size = Size.valueOf(scanner.nextLine().strip().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Choose a size from XS, S, M, L or XL.");
        }

        System.out.print("Color: ");
        String color = scanner.nextLine().strip();

        if (type.equals("2")) {
            return new Pants(name, price, size, color);
        }
        if (type.equals("3")) {
            return new Shirts(name, price, size, color);
        }
        if (type.equals("4")) {
            System.out.print("Jeans fit: ");
            String fit = scanner.nextLine().strip();
            return new Jeans(name, price, size, color, fit);
        }
        if (type.equals("5")) {
            System.out.print("Has a print (yes/no): ");
            String print = scanner.nextLine().strip();
            if (!print.equalsIgnoreCase("yes") && !print.equalsIgnoreCase("no")) {
                throw new IllegalArgumentException("Enter yes or no for the print.");
            }
            boolean hasPrint = print.equalsIgnoreCase("yes");
            return new TShirt(name, price, size, color, hasPrint);
        }
        return new Clothes(name, price, size, color);
    }
}
