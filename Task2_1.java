package com.example.demo2;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.TreeSet;

public class Task2_a_Dictionary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLine()) return;

        int n = Integer.parseInt(sc.nextLine().trim());
        Map<String, TreeSet<String>> latinToEnglish = new TreeMap<>();

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine().trim();
            String[] parts = line.split(" - ");
            String english = parts[0].trim();
            String[] latins = parts[1].split(",\\s*");

            for (String latin : latins) {
                latin = latin.trim();
                latinToEnglish
                        .computeIfAbsent(latin, k -> new TreeSet<>())
                        .add(english);
            }
        }

        System.out.println(latinToEnglish.size());
        for (Map.Entry<String, TreeSet<String>> entry : latinToEnglish.entrySet()) {
            System.out.println(entry.getKey() + " - " + String.join(", ", entry.getValue()));
        }

        sc.close();
    }
}
