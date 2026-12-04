package Week1;

import java.util.Scanner;

public class Nine {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the radius of Circle: ");
		double r = sc.nextDouble();
		double area = 3.14 * r * r;
		System.out.printf("Area of circle is: %.2f", area);
		sc.close();
	}
}
