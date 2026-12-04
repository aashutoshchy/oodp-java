package Week1;

import java.util.Scanner;

public class Six {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the temperature in Celsius: ");
		double tempInCel = sc.nextDouble();
		double tempInFah = tempInCel * 9.0/5.0 + 32;
		System.out.print("Temperature in Fahreinheit is: " + tempInFah);
		sc.close();
	}
}
