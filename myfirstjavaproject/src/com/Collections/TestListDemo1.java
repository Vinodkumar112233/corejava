package com.Collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class TestListDemo1 {

	public static void main(String[] args) {
		
		List<String> a = new ArrayList<>();
		a.add("vinod");
		a.add("Hemanth");
		a.add("Rakesh");
		System.out.println(a);
		a.set(0, "sahitha");
		System.out.println(a);
		System.out.println(a.get(0));
		a.remove(0);
		System.out.println(a);
		
		a.add(0,"vinod");
		
		System.out.println(a);
		
		a.remove("Rakesh");
		System.out.println(a);
		
		System.out.println(a.isEmpty());
		
		System.out.println(a.contains("vinod"));
		for(String i : a) {
			System.out.println(i);
		}
		
		System.out.println("*********************");
		
		for(int i = 0;i < a.size();i++) {
			System.out.println(a.get(i));
		}
		
		System.out.println("*********************");
		
		Iterator<String> itr = a.iterator();
		
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
 
	}

}
