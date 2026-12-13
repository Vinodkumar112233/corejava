package com.Collections;

import java.util.ArrayList;
import java.util.List;

public class TestListDemo8 {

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

            int count = 0;
            boolean alreadyCounted = false;

            for (int k = 0; k < i; k++) {

                if (a.get(i).equals(a.get(k))) {
                    alreadyCounted = true;
                    break;
                }
            }

            if (!alreadyCounted) {

                for (int j = 0; j < a.size(); j++) {

                    if (a.get(i).equals(a.get(j))) {
                        count++;
                    }
                }

                System.out.println(a.get(i) + " : " + count);
            }
        }
    }
}