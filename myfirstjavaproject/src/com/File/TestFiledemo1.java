package com.File;

import java.io.File;
import java.io.IOException;

public class TestFiledemo1 {
	public static void main(String[] args) throws IOException {
		File f = new File("C:\\Users\\vinod\\OneDrive\\Desktop\\JFS-Notes-main\\JFS-Notes-main");
		
		String[]names = f.list();
		
		int count = 0;
		
		for(String n :names) {
			System.out.println(n);
			count ++;
		}
		
		System.out.println(count);
		
		
		
		System.out.println("**************************");
		
		File f1 = new File("C:\\Users\\vinod\\OneDrive\\Desktop\\Test\\vk");
		f1.mkdir();
		
		File f2 = new File(f1,"vinod.txt");
		f2.createNewFile();
		
		

	}
	
	
}


