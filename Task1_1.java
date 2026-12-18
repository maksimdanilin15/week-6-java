package com.example.demo2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Task1_a_Permutations {
    public static void main(String[] args) {
        String input;
        if (args.length > 0) {
            input = String.join(" ", args);
        } else {
            Scanner sc = new Scanner(System.in);
            input = sc.nextLine();
            sc.close();
        }

        List<Integer> nums = parseList(input);
        List<List<Integer>> result = perm(nums);
        System.out.println(result);
    }

    private static List<Integer> parseList(String s) {
        String clean = s.trim().replaceAll("[\\[\\]]", "");
        List<Integer> list = new ArrayList<>();
        if (clean.isEmpty()) return list;
        for (String part : clean.split(",")) {
            list.add(Integer.parseInt(part.trim()));
        }
        return list;
    }

    public static List<List<Integer>> perm(List<Integer> nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, 0, result);
        return result;
    }

    private static void backtrack(List<Integer> nums, int start, List<List<Integer>> result) {
        if (start == nums.size()) {
            result.add(new ArrayList<>(nums));
            return;
        }
        for (int i = start; i < nums.size(); i++) {
            swap(nums, start, i);
            backtrack(nums, start + 1, result);
            swap(nums, start, i);
        }
    }

    private static void swap(List<Integer> list, int i, int j) {
        int temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }
}
