package com.ng;

public class Fibonaci {

	public static void main(String[] args) {
		int a=0,b=1;
		int n=50;
		int sum=0;
		while(sum<=n) {
			System.out.print(""+b);
			sum=a+b;
			a=b;
			b=sum;
		}
	}
}
