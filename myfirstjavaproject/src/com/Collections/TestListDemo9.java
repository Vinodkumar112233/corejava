package com.Collections;

import java.util.ArrayList;
import java.util.List;

public class TestListDemo9 {

    public static void main(String[] args) {

        List<Integer> a = new ArrayList<>();

        a.add(1);
        a.add(55);
        a.add(-45);
        a.add(1);
        a.add(-99);
        a.add(998);
        a.add(55);
        a.add(0);
        a.add(-45);

        for (int i = 0; i < a.size(); i++) {

            for (int j = i + 1; j < a.size(); j++) {

                if (a.get(i).equals(a.get(j))) {

                    a.remove(j);
                    j--;

                }
            }
        }

        System.out.println(a);
    }
}