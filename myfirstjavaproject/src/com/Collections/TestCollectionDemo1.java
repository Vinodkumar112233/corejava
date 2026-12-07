package com.Collections;

import java.util.ArrayList;
import java.util.List;

public class TestCollectionDemo1 {

	public static void main(String[] args) {

		List<Object> l = new ArrayList<>();

		List<Object> l2 = new ArrayList<>();

		l.add(10);

		l.add("vinod");

		l2.addAll(l);

		l2.add(23);

		l2.addAll(l2);

		l.add(1, 100);
		l.add(3, 111);

		l.add(4, 22);

		l.add(10);

		l.add("vinod");

		l2.addAll(l);

		l2.add(23);

		l2.addAll(l2);

		System.out.println(l);
		System.out.println(l2);
		
		
	
		
		

	}

}
