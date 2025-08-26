package com.ng;

public class Swap3 {

	public static void main(String[] args) {
		int a=10;
		int b=20;
	System.out.println("Before swap");
	System.out.println("a="+a+","+"b="+b);
	System.out.println("after swap");
	b=(b=a);
	a=(b=a=b);
	System.out.println("a="+a+","+"b="+b);

	}

}
