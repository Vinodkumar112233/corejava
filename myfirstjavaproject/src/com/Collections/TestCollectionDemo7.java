package com.Collections;
//Find the average of all elements
import java.util.ArrayList;
import java.util.List;

public class TestCollectionDemo7 {

	public static void main(String[] args) {
		List<Integer> a = new ArrayList<>();		
		a.add(23);
		a.add(33);
		a.add(98);
		a.add(23);
		
		int count = 0;
		int sum = 0;
		
		for(int n: a) {
			
			count ++;
			
			sum +=n;
			
		}
		
		System.out.println("Average : "+(sum/count));

	}

}
