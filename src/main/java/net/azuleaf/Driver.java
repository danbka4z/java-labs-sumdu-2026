package net.azuleaf;

import java.util.Scanner;

public class Driver {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Number of items: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Enter a whole number.");
                return;
            }

            int count = scanner.nextInt();
            if (count < 1) {
                System.out.println("Enter a number greater than zero.");
                return;
            }
            scanner.nextLine();

            Clothes[] items = new Clothes[count];
            for (int i = 0; i < items.length; i++) {
                System.out.println("Item " + (i + 1));
                System.out.print("Name: ");
                String name = scanner.nextLine();

                System.out.print("Price in UAH: ");
                if (!scanner.hasNextInt()) {
                    System.out.println("Enter a whole number for the price.");
                    return;
                }
                int price = scanner.nextInt();
                if (price < 0) {
                    System.out.println("Price cannot be negative.");
                    return;
                }
                scanner.nextLine();

                System.out.print("Size: ");
                String size = scanner.nextLine();

                System.out.print("Color: ");
                String color = scanner.nextLine();

                items[i] = new Clothes(name, price, size, color);
            }

            System.out.println("Clothes:");
            for (Clothes item : items) {
                System.out.println(item.toString());
            }
        }
    }
}
