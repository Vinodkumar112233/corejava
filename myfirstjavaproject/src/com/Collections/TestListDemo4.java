package com.Collections;
//Calculate the sum of all elements.
//29. Calculate the average of List elements.
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class TestListDemo4 {

	public static void main(String[] args) {
		List<Integer> a = new ArrayList<>();
		a.add(1);
		a.add(55);
		a.add(45);
		a.add(99);
		a.add(998);

		int sum = 0;
		int count = 0;

		Iterator<Integer> itr = a.iterator();
		while(itr.hasNext()) {
			sum += itr.next();
			count++;
		}
		System.out.println("Sum of All Elements: "+sum);
		System.out.println("Average: "+(sum/count));
	}

}
