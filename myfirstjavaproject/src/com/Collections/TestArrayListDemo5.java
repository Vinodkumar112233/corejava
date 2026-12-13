package com.Collections;

import java.util.ArrayList;
import java.util.List;

// Find common elements between two ArrayLists.

public class TestArrayListDemo5 {

    public static void main(String[] args) {

        List<Integer> a = new ArrayList<>();

        a.add(1);
        a.add(55);
        a.add(33);
        a.add(100);
        a.add(100);

        List<Integer> a1 = new ArrayList<>();

        a1.add(1);
        a1.add(56);
        a1.add(36);
        a1.add(55);
        a1.add(100);
        a1.add(100);

        for(int i = 0; i < a.size(); i++) {

            boolean status = true;

            for(int j = 0; j < a1.size(); j++) {

                if(a.get(i).equals(a1.get(j))) {
                    status = false;
                    break;
                }
            }

            if(!status) {
                System.out.println(a.get(i));
            }
        }
    }
}