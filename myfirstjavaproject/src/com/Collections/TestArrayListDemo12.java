package com.Collections;

import java.util.ArrayList;
import java.util.List;

//Find the missing number from a sequence.
public class TestArrayListDemo12 {

	public static void main(String[] args) {
		List<Integer> a = new ArrayList<>();

		a.add(1);
		a.add(2);
		a.add(3);
		a.add(4);
		a.add(5);
		a.add(7);
		a.add(9);
		
		
		
		int last = a.get(a.size()-1);
		for(int i = 1;i<=last;i++) {
			boolean status = true;
			for(int j = 0;j<a.size();j++) {
				if(i == a.get(j)) {
					status = false;
				}
			}
			if(status) {
				System.out.println(i);
			}
			
		}
		

	}

}
