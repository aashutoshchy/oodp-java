package Week1;

import java.util.Scanner;

public class Seven {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter principal amount: ");
		double p = sc.nextDouble();
		
		System.out.print("Enter time period: ");
		double t = sc.nextDouble();
		
		System.out.print("Enter rate: ");
		double r = sc.nextDouble();
		
		double si = (p*t*r)/100.0;
		System.out.println("Simple Intereset is: " + si);
		
		sc.close();
	}
}
