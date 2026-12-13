package com.Collections;

import java.util.ArrayList;
import java.util.List;

public class TestArrayListDemo1 {

	public static void main(String[] args) {
		List<Integer> a = new ArrayList<>();

		a.add(1);
		a.add(55);
		a.add(-45);
		a.add(1);
		a.add(-99);
		a.add(998);
		a.add(55);
		a.add(0);
		a.add(-45);

		a.add(0, 25);

		System.out.println(a);

		int middle = a.size() / 2;

		a.add(middle, 33);

		System.out.println(a);

	}

}
