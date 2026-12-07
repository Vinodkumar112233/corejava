package com.SerializationAndDeserialization;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Employee implements Serializable {
	String empname = "vinod";
	String password = "vinod123";
}

public class TestSerialdemo1 {
	public static void main(String[] args) throws IOException {

		Employee emp = new Employee();

		File f = new File("C:\\Users\\vinod\\OneDrive\\Desktop\\Test\\vinod.sre");
		FileOutputStream fos = new FileOutputStream(f);

		try (ObjectOutputStream oos = new ObjectOutputStream(fos)) {

			oos.writeObject(emp);
		}

	}

}
