package Week4_Tutorial;

public class UncheckedException {
	public static void main(String[] args) {
		
		int num1 = 10, num2 = 0;
		int[] arr = {1,2,3,4,5};
		
		try {			
			System.out.print(arr[5]);
			int result = num1/num2;
			System.out.print("Output is: " + result);
		} catch (ArithmeticException e) {
			System.out.print(e.getMessage());
		} catch(Exception e) {
			System.out.print("Ecception " + e.getMessage());
		}
		
		
		System.out.println("Important Part of the program.");
		System.out.println("Important Part of the program.");
		System.out.println("Important Part of the program.");
		System.out.println("Important Part of the program.");
	}
}
