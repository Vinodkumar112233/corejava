package com.File;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class Testdemo2 {

	public static void main(String[] args) throws IOException, InterruptedException {

		File f = new File("C:\\Users\\vinod\\OneDrive\\Desktop\\Test\\vinod.txt");
		FileReader fr = new FileReader(f);

		try(BufferedReader br = new BufferedReader(fr)){
			String line = br.readLine();
			
			
			while(line != null) {
				System.out.println(line);
				line = br.readLine();
			}
		}

	}

}
