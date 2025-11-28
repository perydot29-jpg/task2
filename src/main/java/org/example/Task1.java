package org.example;

import java.util.Random;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        Random random = new Random();
        System.out.printf("Введите количество чисел в массиве:");
        int arrLength=scanner.nextInt();
        int[] arr=new int[arrLength];
        for(int i=0;i<arrLength;i++){
            arr[i]=random.nextInt();
        }
        int maxNumber=findMaxAbsNumber(arr,arrLength);
        System.out.println("В массиве:");
        for (int number:arr) {
            System.out.println(Integer.toString(number));
        }
        System.out.println("Максимальное значение по модулю: "+Integer.toString(maxNumber));
    }
    public static int findMaxAbsNumber(int[] arr,int arrLength){
        int maxNumber=arr[0];
        for(int i=0;i<arrLength;i++){
            if(Math.abs(arr[i])>Math.abs(maxNumber)){
                maxNumber=arr[i];
            }
        }
        return maxNumber;
    }
}
