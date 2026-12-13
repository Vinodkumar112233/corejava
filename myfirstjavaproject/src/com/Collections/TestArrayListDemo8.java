package com.Collections;

import java.util.ArrayList;
import java.util.List;

public class TestArrayListDemo8 {

    public static void main(String[] args) {

        List<Integer> a = new ArrayList<>();

        a.add(10);
        a.add(20);
        a.add(30);
        a.add(40);
        a.add(50);

        List<Integer> a1 = new ArrayList<>();

        for(int i = a.size()-1; i >= 0; i--) {

            a1.add(a.get(i));

        }

        System.out.println(a1);
    }
}