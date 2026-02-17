package com.classmethods;

public class StrongNumber {

public static void main(String[] args) {
	int given =145;
	boolean check = checkStrongNo(given);
	
	if(check)
	{
		System.out.println("given no is strong");
	}
	else
	{
		System.out.println("not a strong number");
	}
}

private static boolean checkStrongNo(int n) {
	int output=0;
	int origin=n;
     while(n>0)
     {
    	 int st=n%10;
    	 output=output+fact(st);
    	 n=n/10;
     }
     
     return output==origin;
}
     private static int fact(int n) {
 		int prod = 1;
 		for (int i = 1; i <= n; i++) {
 			prod = prod * i;
 		}
 		return prod;
}
 
}
