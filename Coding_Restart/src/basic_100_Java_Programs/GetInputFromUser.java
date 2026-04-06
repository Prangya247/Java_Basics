package basic_100_Java_Programs;

import java.util.Scanner;

public class GetInputFromUser {

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter Your name ");
		String name = scn.next();
		System.out.println("name ="+ name);

	}

}
