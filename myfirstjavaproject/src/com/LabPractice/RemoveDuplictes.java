package com.LabPractice;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RemoveDuplictes {

	public static void main(String[] args) {
		List<Integer> a = new ArrayList<>();

		a.add(10);
		a.add(10);
		a.add(20);
		a.add(20);
		
		a.add(30);
		a.add(40);
		a.add(30);

		Set<Integer> b = new HashSet<>();
		Set<Integer> c = new HashSet<>();
		
		for(int i = 0;i<a.size();i++) {
			if(!b.add(a.get(i))) {
				c.add(a.get(i));
			}
	
		}
		System.out.println(c);
		
		

	}
}
