package com.Collections;

import java.util.ArrayList;
import java.util.List;

public class TestCollectionDemo4 {

    public static void main(String[] args) {

        List<Integer> a = new ArrayList<>();

        a.add(12);
        a.add(12);
        a.add(22);
        a.add(20);
        a.add(22);

        for(int i = 0;i<a.size();i++) {
        	int count = 0 ;
        	
        	boolean status = true;
        	
        	for(int j = 0;j<i;j++) {
        		if(a.get(i).equals(a.get(j))) {
        			status = false;
        			break;
        		}
        	}
        	if(!status) {
        		continue;
        	}
        	
        	for(int k = 0;k<a.size();k++) {
        		if(a.get(i).equals(a.get(k))) {
        			count ++;
        		}
        	}
        	System.out.println(a.get(i) + "=" + count);
        }
    }
}