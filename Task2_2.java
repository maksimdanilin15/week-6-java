package com.example.demo2;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Task2_b_Sales {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, TreeMap<String, Integer>> buyers = new TreeMap<>();

        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;

            String[] parts = line.split("\\s+");
            if (parts.length < 3) continue;

            String buyer = parts[0];
            String product = parts[1];
            int qty = Integer.parseInt(parts[2]);

            buyers
                    .computeIfAbsent(buyer, k -> new TreeMap<>())
                    .merge(product, qty, Integer::sum);
        }

        for (Map.Entry<String, TreeMap<String, Integer>> b : buyers.entrySet()) {
            System.out.println(b.getKey() + ":");
            for (Map.Entry<String, Integer> p : b.getValue().entrySet()) {
                System.out.println(p.getKey() + " " + p.getValue());
            }
        }

        sc.close();
    }
}
