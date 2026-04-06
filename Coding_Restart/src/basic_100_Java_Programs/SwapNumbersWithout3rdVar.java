package basic_100_Java_Programs;

import java.util.Scanner;

public class SwapNumbersWithout3rdVar {

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter two numbers");
		int a = scn.nextInt();
		int b= scn.nextInt();
		a= a+b;
		b= a-b;
		a= a-b;
		 System.out.println("a="+a+"b="+b);

	}

}
