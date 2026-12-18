package com.example.demo2;

import java.util.Scanner;
import java.util.TreeSet;

public class Task3_b_Languages {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;

        int n = sc.nextInt();
        TreeSet<String> allKnow = new TreeSet<>();
        TreeSet<String> anyKnow = new TreeSet<>();

        for (int i = 0; i < n; i++) {
            int k = sc.nextInt();
            TreeSet<String> current = new TreeSet<>();
            for (int j = 0; j < k; j++) {
                current.add(sc.next());
            }
            anyKnow.addAll(current);
            if (i == 0) {
                allKnow.addAll(current);
            } else {
                allKnow.retainAll(current);
            }
        }

        System.out.println(allKnow.size());
        for (String lang : allKnow) {
            System.out.println(lang);
        }

        System.out.println(anyKnow.size());
        for (String lang : anyKnow) {
            System.out.println(lang);
        }

        sc.close();
    }
}
