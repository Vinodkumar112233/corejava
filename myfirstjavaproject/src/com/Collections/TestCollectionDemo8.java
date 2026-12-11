package com.Collections;

import java.util.ArrayList;
import java.util.List;

//. Find the maximum element.

public class TestCollectionDemo8 {

	public static void main(String[] args) {
		List<Integer> a = new ArrayList<>();		
		a.add(23);
		a.add(33);
		a.add(98);
		
		
		int max = a.get(0);
		int min = a.get(0);
	    
		for(int i: a) {
			if(i>max) {
				max = i;
			}
			if(i<min){
				min = i;
			}
		}
		System.out.println(max);
		System.out.println(min);


	}

}
