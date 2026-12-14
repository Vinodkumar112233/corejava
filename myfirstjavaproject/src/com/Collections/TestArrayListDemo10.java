package com.Collections;

import java.util.ArrayList;
import java.util.List;

public class TestArrayListDemo10 {

	public static void main(String[] args) {
		 List<Integer> a = new ArrayList<>();

	        a.add(10);
	        a.add(0);
	        a.add(20);
	        a.add(0);
	        
	        a.add(30);
	        a.add(0);
	        a.add(40);
	        a.add(50);
	        
	        System.out.println(a);
	        int k = 0;
	       for(int i = 0;i<a.size();i++) {
	    	   if(a.get(i) != 0) {
	    		   int temp = a.get(i);
	    		   a.remove(i);
	    		  a. add(k,temp);
	    		  k++;
	    			   
	    		   
	    	   }
	       }
	        System.out.println(a);
	}

}
