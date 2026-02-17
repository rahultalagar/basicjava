package com.javabasicpackage;

public class Conditionalstatements {

	public static void main(String[] args) {
		int money= 100;
		int driving=19;
		if(money >= 100)
		{
			System.out.println("Watch movie have fun");
		}
		
		if(driving>=18 && driving<=62)
		{
			System.out.println("eligible for driving ");
		}
		else
		{
			System.out.println("not eligible for driving  go home");
		}
		
		
		
		
		int age =1;
		if(age>=22 && age <=32)
		{
			System.out.println("in range ");
			
		}
		else
		{
			System.out.println("not in range ");
		}
		
		
		
	
		int fizzbuzz=3;
		if(fizzbuzz == 1)
		{
			System.out.println("watch movie ");
		}
		else if(fizzbuzz == 2)
		{
			System.out.println("do racing ");
		}
		else if(fizzbuzz ==3)
		{
			System.out.println("both watch movie and do racing ");
		}
		else
		{
			System.out.println("no fizz no buzz ");
		}
	}
}
