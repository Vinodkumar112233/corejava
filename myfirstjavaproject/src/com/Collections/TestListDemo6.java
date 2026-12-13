package com.Collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

//Count positive and negative numbers.
public class TestListDemo6 {

	public static void main(String[] args) {
		List<Integer> a = new ArrayList<>();
		a.add(1);
		a.add(55);
		a.add(-45);
		a.add(-99);
		a.add(998);
		a.add(0);
		int pCount = 0;
		int nCount = 0;
		Iterator<Integer> i = a.iterator();
		while(i.hasNext()) {
			if(i.next() >=0) {
				pCount++;
			}else {
				nCount++;
			}
		}
		System.out.println("Positive Numbers : "+pCount);
		System.out.println("Negative Numbers: "+nCount);
		
	}

}
