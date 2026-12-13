package net.azuleaf;

import java.util.ArrayList;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Запускає консольне меню для роботи з одягом.
 */
public class Driver {

    /**
     * Зчитує команди й виконує їх, доки користувач не вибере вихід.
     *
     * @param args аргументи командного рядка
     */
    public static void main(String[] args) {
        ArrayList<Clothes> items = new ArrayList<>();

        System.out.println("Clothes wardrobe");

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("1. Add clothes");
                System.out.println("2. Add pants");
                System.out.println("3. Add shirts");
                System.out.println("4. Show all clothes");
                System.out.println("5. Exit");
                System.out.print("Choose an option: ");

                if (!scanner.hasNextLine()) {
                    return;
                }
                String option = scanner.nextLine().strip();

                if (option.equals("1") || option.equals("2") || option.equals("3")) {
                    try {
                        Clothes item = readClothes(scanner, option);
                        items.add(item);
                        System.out.println("Clothes added.");
                    } catch (NumberFormatException e) {
                        System.out.println("Enter a whole number for the price.");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                } else if (option.equals("4")) {
                    if (items.isEmpty()) {
                        System.out.println("No clothes added yet.");
                    } else {
                        for (Clothes item : items) {
                            System.out.println(item.toString());
                        }
                    }
                } else if (option.equals("5")) {
                    return;
                } else {
                    System.out.println("Choose an option from 1 to 5.");
                }

                System.out.println();
            }
        } catch (NoSuchElementException e) {
            System.out.println("Input closed.");
        }
    }

    /**
     * Зчитує поля з консолі й створює предмет одягу.
     *
     * @param scanner джерело введення
     * @param option пункт меню для створення одягу
     * @return створений предмет одягу
     * @throws IllegalArgumentException якщо введені дані некоректні
     */
    private static Clothes readClothes(Scanner scanner, String option) {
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

        if (option.equals("2")) {
            return new Pants(name, price, size, color);
        }
        if (option.equals("3")) {
            return new Shirts(name, price, size, color);
        }
        return new Clothes(name, price, size, color);
    }
}
