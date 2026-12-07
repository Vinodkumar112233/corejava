package com.SerializationAndDeserialization;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class TestDeserializedemo1 {
	public static void main(String[] args) throws IOException, ClassNotFoundException {
		
		File f = new File("C:\\Users\\vinod\\OneDrive\\Desktop\\Test\\vinod.sre");
		
		FileInputStream fis = new FileInputStream(f);
		try(ObjectInputStream ois = new ObjectInputStream(fis)){
			Employee emp = (Employee) ois.readObject();
			
			System.out.println(emp.empname);
			System.out.println(emp.password);
		}
		
		
		
	}

}
