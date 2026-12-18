package com.example.demo2;

import java.util.Scanner;

public class Task1_c_MaxArea {
    public static void main(String[] args) {
        String input;
        if (args.length > 0) {
            input = args[0];
        } else {
            Scanner sc = new Scanner(System.in);
            input = sc.nextLine();
            sc.close();
        }

        int[] height = parseArray(input);
        System.out.println(maxArea(height));
    }

    private static int[] parseArray(String s) {
        String[] parts = s.trim().split(",");
        int[] arr = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            arr[i] = Integer.parseInt(parts[i].trim());
        }
        return arr;
    }

    public static int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int max = 0;

        while (left < right) {
            int h = Math.min(height[left], height[right]);
            int area = h * (right - left);
            if (area > max) max = area;

            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return max;
    }
}
