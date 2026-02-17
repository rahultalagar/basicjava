package com.classmethods;

public class GetFact {
	public static void main(String[] args) {
		GetFact.fact(5);
	}

	private static void fact(int n) {
		int prod = 1;
		for (int i = 1; i <= n; i++) {
			prod = prod * i;
		}
		System.out.println("fact " + prod);

	}
}