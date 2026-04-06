package basic_100_Java_Programs;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = scn.nextInt();
		int reverse =0;
		while (n!=0) {
			reverse = reverse * 10;
			reverse = reverse + n%10;
			n = n/10;
		}
		System.out.println("Reverse of entered number is "+reverse);

	}

}
