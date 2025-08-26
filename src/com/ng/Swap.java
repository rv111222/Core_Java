package com.ng;

public class Swap {

	public static void main(String[] args) {
		int a=10;
		int b=20;
	System.out.println("Before swap");
	System.out.println("a="+a+","+"b="+b);
	System.out.println("after swap");
	int temp = a;
	a=b;
	b=temp;
	
	System.out.println("a="+a+","+"b="+b);

	}

}
