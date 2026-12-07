package com.oops.Abstraction2;

public class DriverClass {

	public static void main(String[] args) {
		
		Mobile i = new IQoo();
		i.camera();
		i.security();
		i.sound();
		
		System.out.println("********************************");
		
		Mobile v = new Vivo();
		v.camera();
		v.sound();
		v.security();
		
		
		System.out.println("********************************");
		
		
		Mobile a = new Iphone();
		a.camera();
		a.security();
		a.sound();
		a.splitScree();

	}

}
