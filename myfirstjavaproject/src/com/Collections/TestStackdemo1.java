package com.Collections;

import java.util.Stack;

public class TestStackdemo1 {

	public static void main(String[] args) {
		Stack<Integer> a= new Stack<>();
		
		a.push(12);
		a.push(344);
		a.push(2444);
		a.push(0);
		
		
		System.out.println(a);
//		System.out.println(a.peek());
//		System.out.println(a.pop());
//		System.out.println(a);
//		System.out.println(a.pop());
//		System.out.println(a);
//		
//		if(a.empty()) {
//			a.add(34);
//		}else {
//			a.add(77);
//		}
//		System.out.println(a);
		
		System.out.println(a.search(12));
		System.out.println(a.search(0));
		System.out.println(a.search(2444));
		
	}

}
