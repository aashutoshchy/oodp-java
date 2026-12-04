package Week1;

import java.util.Scanner;

public class Five {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the length of one side: ");
		Double l = sc.nextDouble();
		Double area = l*l;
		System.out.print("\nArea of Square is: " + area);
	}
}
