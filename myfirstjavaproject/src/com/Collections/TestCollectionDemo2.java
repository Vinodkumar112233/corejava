package com.Collections;

import java.util.ArrayList;
import java.util.List;

public class TestCollectionDemo2 {

	public static void main(String[] args) {

		List<Object> l = new ArrayList<>();

		l.add(20);
		l.add(30);
		l.add(40);
		l.add(50);

//		System.out.println(l);

		l.set(1, 100);

		List<Object> l2 = new ArrayList<>();

		l2.addAll(l);

		System.out.println(l);
		System.out.println(l2);

		System.out.println(l.size());

		l.sort(null);
		System.out.println(l);

	}

}
