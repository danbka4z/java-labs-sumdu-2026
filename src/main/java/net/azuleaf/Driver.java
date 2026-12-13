package net.azuleaf;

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
        Wardrobe wardrobe = new Wardrobe();

        System.out.println("Clothes wardrobe");

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("1. Add clothes");
                System.out.println("2. Show all clothes");
                System.out.println("3. Exit");
                System.out.print("Choose an option: ");

                if (!scanner.hasNextLine()) {
                    return;
                }
                String option = scanner.nextLine().strip();

                if (option.equals("1")) {
                    try {
                        Clothes item = readClothes(scanner);
                        wardrobe.add(item);
                        System.out.println("Clothes added.");
                    } catch (NumberFormatException e) {
                        System.out.println("Enter a whole number for the price.");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                } else if (option.equals("2")) {
                    if (wardrobe.size() == 0) {
                        System.out.println("No clothes added yet.");
                    } else {
                        for (int i = 0; i < wardrobe.size(); i++) {
                            System.out.println(wardrobe.get(i).toString());
                        }
                    }
                    System.out.println("Total clothes created: " + Clothes.getCount());
                } else if (option.equals("3")) {
                    return;
                } else {
                    System.out.println("Choose 1, 2 or 3.");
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
     * @return створений предмет одягу
     * @throws IllegalArgumentException якщо введені дані некоректні
     */
    private static Clothes readClothes(Scanner scanner) {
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

        return new Clothes(name, price, size, color);
    }
}
