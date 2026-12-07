package com.oops.Abstraction2;

public class IQoo implements Mobile{

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	@Override
	public void camera() {
		System.out.println("Camera is Good");
		System.out.println("50 MP");
	}

	@Override
	public void sound() {
		System.out.println("Sound is Good");
		System.out.println("Stereo Sound !!");
	}

	@Override
	public void security() {
		System.out.println("Security is Good ");
		System.out.println("But Somewhere not perfect !!");
		
	}

}
