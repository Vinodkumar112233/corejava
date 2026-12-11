package com.Collections;

//LEVEL 1: Basic List Operations (1–20)
import java.util.ArrayList;
import java.util.List;

public class TestCollectionDemo5 {

	public static void main(String[] args) {
		List<Object> a = new ArrayList<>();
		a.add(23);
		a.add(33);
		a.add(98);
		a.add(23);
		a.isEmpty();

		System.out.println(a.indexOf(34434));

		System.out.println(a.lastIndexOf(23));

		List<Object> a1 = new ArrayList<>();

		a1.addAll(a);
		System.out.println(a1);

		System.out.println("****************");

		a1.toArray();
		System.out.println(a1);

	}

}
