package com.Collections;

import java.util.ArrayList;
import java.util.List;

public class TestArrayListDemo4 {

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
        
        for(int i = 0;i<a.size();i++) {
        	int count = 0;
        	boolean status = true;
        	
        	for(int j = 0;j<i;j++) {
        		if(a.get(i).equals(a.get(j))) {
        			status = false;
        			break;
        		}
        	}
        	
        	if(status) {
        		for(int k = 0;k<a.size();k++) {
        			if(a.get(i).equals(a.get(k))) {
        				count++;
        				
        			}
        			
        		}
        		if(count == 1) {
        			System.out.println(a.get(i));
        			
        		
        		}
        		
        	}
        }
        
   

	}

}
