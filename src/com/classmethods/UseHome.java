package com.classmethods;

public class UseHome {

	static int value = 3;
	int num = 45;// global variable

	void run() {
		System.out.println("non sdtatic run method");

	}

	static void execute() {
		System.out.println("static execute methods");

	}

	public static void main(String[] args) {
		int num = 3;// local variable
		System.out.println("Local value :n=" + num);
		System.out.println("==============");
		System.out.println("Global static value : value = " + UseHome.value);
		UseHome.execute();
		System.out.println("=================");
		
//		object creation
		UseHome h1 = new UseHome();
		
		
		System.out.println("non static num = " + h1.num);
		


	}

}
