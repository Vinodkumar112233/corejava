package com.ExceptionHandling;

import java.io.File;
import java.io.IOException;

public class Testdemo5 {

	public static void main(String[] args)throws IOException {

		File f = new File("D:\\Users\\vinod\\OneDrive\\Desktop\\Test\\vinod.txt");
		try {
			boolean status = f.createNewFile();
			if (status) {
				System.out.println("file has been created Successfull !");
			} else {
				System.out.println("something Went Wrong");
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
