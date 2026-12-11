package com.Collections;
//LEVEL 2: Basic Logic Building (21–40)
import java.util.ArrayList;
import java.util.List;

public class TestCollectionDemo6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer> a = new ArrayList<>();		
		a.add(23);
		a.add(33);
		a.add(98);
		a.add(23);
		
		int sum = 0;
		
		for(int n : a) {
			sum += n;
		}
		System.out.println(sum);
		


	}

}
