package com.oops.Abstraction2;

public class Iphone implements Mobile{

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	
	@Override
	public void camera() {
		System.out.println("Camera is Best");
		System.out.println("150 MP");
	}

	@Override
	public void sound() {
		System.out.println("Sound is Best");
		System.out.println("Stereo Sound !!");
	}

	@Override
	public void security() {
		System.out.println("Security is Good ");
		System.out.println("But Somewhere not perfect !!");
		
	}
	
	
}
