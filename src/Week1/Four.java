package Week1;

import java.util.Scanner;

public class Four {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int a, b, c;
		double area, semiPeri;
		
		System.out.print("Enter the value of a: ");
		a = sc.nextInt();
		
		System.out.print("Enter the value of b: ");
		b = sc.nextInt();
		
		System.out.print("Enter the value of c: ");
		c = sc.nextInt();
		
		semiPeri = (a+b+c)/2.0;
		
		System.out.println("S Value is: " + semiPeri);
		
		area = Math.sqrt(semiPeri*(semiPeri-a) * (semiPeri-b) *(semiPeri-c));
		System.out.println("Area is: " + area);
		
	}
}
