package com.ng;

import java.util.concurrent.TimeUnit;

public class Main
{
	public static void main(String[] args){
		int count =0;
		long start = System.nanoTime();
		for(int i=100000;i<999999;i++){
			
			String str = String.valueOf(i);	
			if(str.charAt(0)==str.charAt(str.length()-1)) {
			int reversednbr =0;
			int orgiginalnbr =i;
			while(orgiginalnbr!=0){
				int remainder = orgiginalnbr%10;
				reversednbr= reversednbr*10+remainder;
				orgiginalnbr/=10;
			}
			if(i==reversednbr){
				count++;
				System.out.println(i+" is palindrome");
			}
			else
				System.out.println(i+" is not palindrome");
		}
//		else
//		System.out.println("skipped and this nbr "+i+" not palindrlome");	
			
		}
		
		System.out.println("time taken to process: "+TimeUnit.NANOSECONDS.toSeconds(System.nanoTime()-start));
		System.out.println(count);
	}
}
