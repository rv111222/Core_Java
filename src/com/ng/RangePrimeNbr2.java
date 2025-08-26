package com.ng;

public class RangePrimeNbr2 {

	public static void main(String[] args) {
		int a=100;

		for(int i=2;i<=a;i++)
		{
			if(i==2 || i==3)
				System.out.println(i+" is prime");
			else {
				int count=0;

				for(int j=2;j<=i;j++) {
					if(i%j==0)
						count++;

				}
				if(count==1)
					System.out.println(i+" is prime");
				else
					System.out.println(i+" is not prime");
			}
		}

	}
}
