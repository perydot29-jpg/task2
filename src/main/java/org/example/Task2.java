package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        System.out.printf("Введите количество чисел в списке:");
        int length = scanner.nextInt();
        ArrayList<Double> list = new ArrayList<>();
        for(int i=0;i<length;i++){
            list.add(random.nextDouble()+random.nextInt());
        }
        sort(list);
        for (double n : list) {
            System.out.println(Double.toString(n));
        }
    }

    public static void sort(List<Double> list) {
        if (list.size() < 2) {
            return;
        }
        int mid = list.size()/2;
        List<Double> left = new ArrayList<Double>(list.subList(0, mid));
        List<Double> right = new ArrayList<Double>(list.subList(mid,list.size()));

        sort(left);
        sort(right);
        merge(left, right, list);
    }

    private static void merge(
            List<Double> left, List<Double> right, List<Double> list) {
        int leftIndex = 0;
        int rightIndex = 0;
        int listIndex = 0;

        while (leftIndex < left.size() && rightIndex < right.size()) {
            if (left.get(leftIndex) < right.get(rightIndex)) {
                list.set(listIndex++, left.get(leftIndex++));
            } else {
                list.set(listIndex++, right.get(rightIndex++));
            }
        }
        while (leftIndex < left.size()) {
            list.set(listIndex++, left.get(leftIndex++));
        }
        while (rightIndex < right.size()) {
            list.set(listIndex++, right.get(rightIndex++));
        }
    }
}
