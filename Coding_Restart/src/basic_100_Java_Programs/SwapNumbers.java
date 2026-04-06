package basic_100_Java_Programs;

import java.util.Scanner;

public class SwapNumbers {

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter 2 Numbers");
		int a = scn.nextInt();
		int b= scn.nextInt();
		
		int c;
		
		c= b;
		b=a;
		a=c;
		
		
				
		System.out.println("a="+a+"b="+b);
	}

}
