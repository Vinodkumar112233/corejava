package com.Collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class TestCollectiondemo10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer> a = new ArrayList<>();
		a.add(23);

		a.add(33);

		a.add(23);

		a.add(33);
		
		
		Iterator<Integer> itr= a.iterator();
		while(itr.hasNext()) {
		System.out.println(itr.next());
		}

	}

}
