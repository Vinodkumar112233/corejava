package com.LabPractice;

public class Testdemo6 {

    public static void main(String[] args) {

        int[] arr = {-1, 2, 3, 4, 5};

        int k = 3;
        int maxSum = Integer.MIN_VALUE;

        for(int i = 0; i < arr.length; i++) {

            int sum = 0;

            for(int j = 0; j < k; j++) {

                int index = (i + j) % arr.length;

                sum += arr[index];
            }

            if(sum > maxSum) {
                maxSum = sum;
            }
        }

        System.out.println(maxSum);
    }
}