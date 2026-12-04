package Week1;

import java.util.Scanner;

public class Eight {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter first number: ");
		int num1 = sc.nextInt();
		
		System.out.print("Enter second number: ");
		int num2 = sc.nextInt();
		
		int addition = num1+num2;
		int subtraction = num1-num2;
		int division = num1/num2;
		int product = num1*num2;
		
		System.out.printf("Addition: %d \nSubtraction: %d \nDivision: %d \nProduct: %d", addition, subtraction, division, product);
		
		sc.close();
	}
}
