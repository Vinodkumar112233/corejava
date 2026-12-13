package com.Collections;

import java.util.ArrayList;
import java.util.List;

public class TestArrayListDemo2 {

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
        
        int max = 0;
        int min = 0;
        
        for(int n: a) {
        	if(n>max) {
        		max = n;
        	}else{
        		min = n;
        		
        	}
        }
        System.out.println(max);
        System.out.println(min);
	}

}
