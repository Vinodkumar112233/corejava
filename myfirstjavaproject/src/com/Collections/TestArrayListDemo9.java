package com.Collections;

import java.util.ArrayList;
import java.util.List;

public class TestArrayListDemo9 {

    public static void main(String[] args) {

        List<Integer> a = new ArrayList<>();

        a.add(10);
        a.add(20);
        a.add(30);
        a.add(40);
        a.add(50);

        int index1 = 0;
        int index2 = 1;

        int temp = a.get(index1);

        a.set(index1, a.get(index2));

        a.set(index2, temp);

        System.out.println(a);
    }
}