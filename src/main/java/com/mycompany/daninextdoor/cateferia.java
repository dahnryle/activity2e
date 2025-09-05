/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package com.mycompany.daninextdoor;
import java.util.*;



/**
 *
 * @author CL2~PC03
 */
public class cateferia {
    

    /**
     * @param args the command line arguments
     */

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Snacks Menu
        HashMap<Integer, String> snacksMenu = new HashMap<>();
        HashMap<Integer, Double> snacksPrice = new HashMap<>();

        // Drinks Menu
        HashMap<Integer, String> drinksMenu = new HashMap<>();
        HashMap<Integer, Double> drinksPrice = new HashMap<>();

        // ID counters
        int snackId = 1;
        snacksMenu.put(snackId, "Hotdog");
        snacksPrice.put(snackId++, 35.0);
        snacksMenu.put(snackId, "Siomai");
        snacksPrice.put(snackId++, 25.0);
        snacksMenu.put(snackId, "Fries");
        snacksPrice.put(snackId++, 30.0);
        snacksMenu.put(snackId, "Burger");
        snacksPrice.put(snackId++, 35.0);
        snacksMenu.put(snackId, "Siopao");
        snacksPrice.put(snackId++, 25.0);
        snacksMenu.put(snackId, "Donut");
        snacksPrice.put(snackId++, 20.0);

        int drinkId = 1;
        drinksMenu.put(drinkId, "Coke");
        drinksPrice.put(drinkId++, 20.0);
        drinksMenu.put(drinkId, "Iced Tea");
        drinksPrice.put(drinkId++, 25.0);
        drinksMenu.put(drinkId, "Mt. Dew");
        drinksPrice.put(drinkId++, 18.0);
        drinksMenu.put(drinkId, "Cold Water");
        drinksPrice.put(drinkId++, 10.0);

        ArrayList<String> purchased = new ArrayList<>();
        double totalCost = 0.0;

        // ===== SNACK SELECTION =====
        System.out.println("========= CAFETERIA MENU =========");
        System.out.println("---------- SNACKS ----------");
        for (Map.Entry<Integer, String> entry : snacksMenu.entrySet()) {
            System.out.println("[" + entry.getKey() + "] " + entry.getValue() + " - " + snacksPrice.get(entry.getKey()) + " pesos");
        }

        System.out.print("Choose a snack (Enter ID): ");
        int snackChoice = sc.nextInt();

        if (!snacksMenu.containsKey(snackChoice)) {
            System.out.println("Invalid snack choice!");
            return;
        }

        String selectedSnack = snacksMenu.get(snackChoice);
        double snackPrice = snacksPrice.get(snackChoice);

        System.out.print("Enter quantity for " + selectedSnack + ": ");
        int snackQty = sc.nextInt();

        double snackTotal = snackPrice * snackQty;
        totalCost += snackTotal;
        purchased.add(selectedSnack + " x " + snackQty);

        // ===== ASK FOR DRINK =====
        System.out.print("Do you want a drink? (Y/N): ");
        sc.nextLine();  // Clear newline
        String drinkAnswer = sc.nextLine();

        if (drinkAnswer.equalsIgnoreCase("Y")) {
            System.out.println("---------- DRINKS ----------");
            for (Map.Entry<Integer, String> entry : drinksMenu.entrySet()) {
                System.out.println("[" + entry.getKey() + "] " + entry.getValue() + " - " + drinksPrice.get(entry.getKey()) + " pesos");
            }

            System.out.print("Choose a drink (Enter ID): ");
            int drinkChoice = sc.nextInt();

            if (!drinksMenu.containsKey(drinkChoice)) {
                System.out.println("Invalid drink choice! Skipping drink.");
            } else {
                String selectedDrink = drinksMenu.get(drinkChoice);
                double drinkPrice = drinksPrice.get(drinkChoice);

                System.out.print("Enter quantity for " + selectedDrink + ": ");
                int drinkQty = sc.nextInt();

                double drinkTotal = drinkPrice * drinkQty;
                totalCost += drinkTotal;
                purchased.add(selectedDrink + " x " + drinkQty);
            }
        }

        // ===== CALCULATE TOTAL =====
        System.out.println("\nSubtotal: " + totalCost);

        double tax = totalCost * 0.12;
        double totalWithTax = totalCost + tax;
        System.out.println("Tax (12%): " + tax);
        System.out.println("Total with tax: " + totalWithTax);

        // ===== DISCOUNT =====
        double discount;
        if (totalWithTax >= 500) {
            discount = totalWithTax * 0.50;
        } else if (totalWithTax >= 200) {
            discount = totalWithTax * 0.35;
        } else {
            discount = totalWithTax * 0.25;
        }

        double finalTotal = totalWithTax - discount;
        System.out.println("Discount: " + discount);
        System.out.println("Final total after discount: " + finalTotal);

        // ===== PAYMENT =====
        System.out.print("Enter cash: ");
        double cash = sc.nextDouble();
        double change = cash - finalTotal;

        if (change < 0) {
            System.out.println("Not enough cash! You still owe: " + (-change));
        } else {
            System.out.println("Change: " + String.format("%.2f", change));

        }

        // ===== SUMMARY =====
        System.out.println("\n========= PURCHASED ITEMS =========");
        for (String item : purchased) {
            System.out.println(item);
        }
        System.out.println("===================================");
        sc.close();
    }
}


