package com.Collections;

import java.util.ArrayList;
import java.util.List;

public class TestListDemo2 {

	public static void main(String[] args) {
		List<String> a = new ArrayList<>();
		a.add("vinod");
		a.add("Hemanth");
		a.add("Rakesh");
		a.add("sahitha");
		a.add("renu");
		a.add("vinod");
		
		a.sort(null);
		
		System.out.println(a);
		a.reversed();
		System.out.println(a.subList(0, 3));
		
		System.out.println("************");
		
		List<String> b = new ArrayList<>();
		b.addAll(a);
		
		System.out.println(b);
		System.out.println(a.equals(b));
		
	}

}
