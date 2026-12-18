package com.example.demo2;

import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class Task3_a_RemoveDuplicates {
    public static void main(String[] args) {
        String input;
        if (args.length > 0) {
            input = String.join(" ", args);
        } else {
            Scanner sc = new Scanner(System.in);
            input = sc.nextLine();
            sc.close();
        }

        String[] parts = input.trim().split("[,\\s]+");
        Set<Integer> unique = new LinkedHashSet<>();
        for (String p : parts) {
            if (!p.isEmpty()) {
                unique.add(Integer.parseInt(p));
            }
        }

        System.out.println(unique);
    }
}
