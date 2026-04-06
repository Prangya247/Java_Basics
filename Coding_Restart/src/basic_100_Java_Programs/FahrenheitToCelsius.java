package basic_100_Java_Programs;

import java.util.Scanner;

public class FahrenheitToCelsius {

	public static void main(String[] args) {
		Scanner scn =new Scanner(System.in);
		
		System.out.println("Enter temperatuere in ferhenite");
        float temp = scn.nextFloat();
        float tempCel = ((temp-32)*5)/9;
        System.out.println("Temp in cel ="+ tempCel);
	}

}
