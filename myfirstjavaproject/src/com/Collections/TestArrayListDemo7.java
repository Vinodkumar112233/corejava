package com.Collections;

import java.util.ArrayList;
import java.util.List;

public class TestArrayListDemo7 {

	public static void main(String[] args) {
		   List<Integer> a = new ArrayList<>();

	        a.add(1);
	        a.add(55);
	        a.add(33);
	        a.add(100);
	        a.add(100);
	        a.sort(null);

	        List<Integer> a1 = new ArrayList<>();

	        a1.add(1);
	        a1.add(56);
	        a1.add(36);
	        a1.add(55);
	        a1.add(100);
	        a1.add(100);
	        a1.sort(null);
	        
	        a.addAll(a1);
	        
	        System.out.println(a);
	}

}
