package com.oops.Abstraction2;

public interface  Mobile {
	
	void camera();
	void sound();
	void security();
	
	default void splitScree() {
		
		System.out.println("Split Screen Provide Multi Tasking !!");
		
	}

}
