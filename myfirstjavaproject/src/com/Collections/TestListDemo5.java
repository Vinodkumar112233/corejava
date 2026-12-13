package com.Collections;
//Count even and odd numbers.
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class TestListDemo5 {

	public static void main(String[] args) {
		List<Integer> a = new ArrayList<>();
		a.add(1);
		a.add(55);
		a.add(45);
		a.add(99);
		a.add(998);
		
		int oddCount = 0;
		int evenCount = 0;
		
		Iterator<Integer> itr = a.iterator();
		while(itr.hasNext()) {
			if(itr.next() % 2 == 0) {
				evenCount++;
				
				
			}else {
				oddCount ++;
			}
			
		}
		System.out.println(evenCount);
		System.out.println(oddCount);

	}

}
