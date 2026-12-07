package com.Collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectiondemo3 {

	public static void main(String[] args) {
		
		Collection<Object> a = new ArrayList<>();
		
		a.add(22);
		a.add("vinod");
		a.add(5.9);
		a.add(70);
		
		System.out.println(a);
		
		for(Object o: a) {
			System.out.println(o); 
		}
		

	}

}
