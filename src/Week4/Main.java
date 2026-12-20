// Aashutosh Chaudhary (np03cs4a250166)

package Week4;
import java.io.*;
import java.util.Scanner;

static class NegativeNumberException extends Exception {
	NegativeNumberException(String message) {
		super(message);
	}
}

static class MyCheckedException extends Exception {
    MyCheckedException(String message) { super(message); }
}

static class InvalidAgeException extends Exception {
    InvalidAgeException(String message) { super(message); }
}

static class InvalidMarksException extends Exception {
    InvalidMarksException(String message) { super(message); }
}

public class Main {
	
	public static void main(String[] args) {
		q1();
		q2();
		q3();
		q4();
		q5();
		q6();
		q7();
		q8();
		q9();
		q10();
		q11();
		q12();
		q13();
		q14();
		q15();
		q16();
		q17();
		q18();
		q19();
		q20();
		q21();
		q22();
		q23();
		q24();
		q25();
	}
	
	static void q1() {
		try {
			int x = 10/0;
		} catch (Exception e) {
			System.out.println("Exception: " + e);
		}
		
		try {
			throw new Error("Serious Problem");
		} catch (Error e) {
			// TODO: handle exception
		}
	}
	
	static void q2() {
		try {
			int x = 5/0;
		} catch (ArithmeticException e) {
			System.out.println("Cannot divide by zero.");
		}
	}
	
	static void q3() {
		 /*
	     Throwable
	      ├── Error
	      │    └── StackOverflowError, OutOfMemoryError
	      └── Exception
	           ├── IOException (checked)
	           │    └── FileNotFoundException
	           └── RuntimeException (unchecked)
	                ├── ArithmeticException
	                ├── NullPointerException
	                └── ArrayIndexOutOfBoundsException
	    */
		 // RuntimeException example
        try {
            int x = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException (RuntimeException child)");
        }

        // Exception example (checked)
        try {
            throw new java.io.IOException("File problem");
        } catch (Exception e) {
            System.out.println("IOException (Exception child)");
        }

        // Error example
        try {
            throw new Error("Serious problem");
        } catch (Throwable t) {
            System.out.println("Error (Throwable child)");
        }
	}
	
	static void q4() {
		try {
			int[] arr = new int[3];
			String s = null;
			
			System.out.println(10/0); // Arithmetic Exception
			System.out.println(arr[5]); // ArrayIndexOutOfBoundsException
			System.out.println(s.length()); //NullPointerException
		} catch (ArithmeticException e) {
			System.out.println("Arithmetic Exception");
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("ArrayIndexOutOfBoundsException");
		} catch (NullPointerException e) {
			System.out.println("NullPointerException");
		}
	}
	
	static void q5() {
		
		// Checked
		try {
			FileReader fr = new FileReader("missing.txt");
		} catch (FileNotFoundException e) {
			System.out.println("Checked Exception: File not found.");
		}
		
		// Unchecked
		try {
			int x = 10/0;
		} catch (ArithmeticException e) {
			System.out.println("Unchecked Exception: Cannot divide by zero.");
		}
	}
	
	static void q6() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int n = sc.nextInt();
		
		try {
			if (n < 0) {
				throw new NegativeNumberException("Negative numbers not allowed.");
			}
			
			System.out.println("You entered " + n);
			
		} catch (NegativeNumberException e) {
			System.out.println(e.getMessage());
		}
	}
	
	static void q7() {
	    try {
	        String s = "abc";
	        int n = Integer.parseInt(s);     // NumberFormatException
	        int[] arr = new int[3];
	        System.out.println(arr[5]);      // ArrayIndexOutOfBoundsException
	    } catch (NumberFormatException e) {
	        System.out.println("Not a valid number");
	    } catch (ArrayIndexOutOfBoundsException e) {
	        System.out.println("Invalid array index");
	    } catch (Exception e) {
	        System.out.println("Some other exception");
	    }
	}
	
	static void q8() {
	    try {
	        System.out.println("Outer try");

	        try {
	            int[] arr = new int[3];
	            System.out.println(arr[5]);   // ArrayIndexOutOfBoundsException
	        } catch (ArithmeticException e) {
	            System.out.println("Inner catch: Arithmetic");
	        }

	    } catch (ArrayIndexOutOfBoundsException e) {
	        System.out.println("Outer catch: Array index problem");
	    }
	}
	
	static void q9() {
	    Scanner sc = new Scanner(System.in);
	    System.out.print("Enter your age: ");
	    int age = sc.nextInt();

	    try {
	        if (age < 0) {
	            throw new IllegalArgumentException("Invalid age");
	        }
	        System.out.println("Your age is " + age);
	    } catch (IllegalArgumentException e) {
	        System.out.println(e.getMessage());
	    }
	}
	
	static int divide(int a, int b) throws Exception {
	    if (b == 0) {
	        throw new Exception("Cannot divide by zero");
	    }
	    return a / b;
	}

	static void q10() {
	    try {
	        int result = divide(10, 0);
	        System.out.println(result);
	    } catch (Exception e) {
	        System.out.println("Handled in calling method: " + e.getMessage());
	    }
	}
	
	static void q11() {
	    try {
	        int x = 10 / 0;
	    } catch (ArithmeticException e) {
	        System.out.println("Cannot divide by zero");
	    } finally {
	        System.out.println("Finally block always runs");
	    }
	}
	
	// Q11: finally block
	static void q11() {
	    try {
	        int x = 10 / 0;
	    } catch (ArithmeticException e) {
	        System.out.println("Cannot divide by zero");
	    } finally {
	        System.out.println("Finally block always runs");
	    }
	}

	// Q12: finally runs even with return
	static int test() {
	    try {
	        return 1;
	    } finally {
	        System.out.println("Finally runs even after return");
	    }
	}
	static void q12() {
	    System.out.println("Returned: " + test());
	}

	static void q13() {
	    try (BufferedReader br = new BufferedReader(new FileReader("sample.txt"))) {
	        System.out.println(br.readLine());
	    } catch (IOException e) {
	        System.out.println("File problem: " + e.getMessage());
	    }
	}

	// Q14: multi-catch
	static void q14() {
	    try {
	        String s = null;
	        System.out.println(s.length());
	    } catch (ArithmeticException | NullPointerException e) {
	        System.out.println("Caught: " + e);
	    }
	}

	// Q15: propagation using throws
	static void method3() throws Exception {
	    throw new Exception("Error from method3");
	}
	static void method2() throws Exception {
	    method3();
	}
	static void q15() {
	    try {
	        method2();
	    } catch (Exception e) {
	        System.out.println("Caught in q15: " + e.getMessage());
	    }
	}

	// Q16: rethrowing
	static void q16() {
	    try {
	        try {
	            int x = 10 / 0;
	        } catch (ArithmeticException e) {
	            System.out.println("Inner caught, rethrowing");
	            throw e;
	        }
	    } catch (ArithmeticException e) {
	        System.out.println("Outer caught the rethrown exception");
	    }
	}

	// Q17: custom checked exception
	static void check(int n) throws MyCheckedException {
	    if (n < 0) throw new MyCheckedException("Negative value");
	}
	static void q17() {
	    try {
	        check(-1);
	    } catch (MyCheckedException e) {
	        System.out.println("Checked exception: " + e.getMessage());
	    }
	}

	// Q18: InvalidAgeException
	static void checkAge(int age) throws InvalidAgeException {
	    if (age < 18) throw new InvalidAgeException("Age is below 18");
	    System.out.println("Eligible");
	}
	static void q18() {
	    try {
	        checkAge(15);
	    } catch (InvalidAgeException e) {
	        System.out.println(e.getMessage());
	    }
	}

	// Q19: handle user input errors
	static void q19() {
	    Scanner sc = new Scanner(System.in);
	    System.out.print("Enter a number: ");
	    try {
	        int n = Integer.parseInt(sc.nextLine());
	        System.out.println("You entered: " + n);
	    } catch (NumberFormatException e) {
	        System.out.println("Invalid input, please enter digits only");
	    }
	}

	// Q20: exception chaining
	static void q20() {
	    try {
	        try {
	            int x = 10 / 0;
	        } catch (ArithmeticException e) {
	            throw new Exception("Something went wrong", e);
	        }
	    } catch (Exception e) {
	        System.out.println("Message: " + e.getMessage());
	        System.out.println("Cause: " + e.getCause());
	    }
	}

	// Q21: finally to close a resource
	static void q21() {
	    BufferedReader br = null;
	    try {
	        br = new BufferedReader(new FileReader("sample.txt"));
	        System.out.println(br.readLine());
	    } catch (IOException e) {
	        System.out.println("File problem");
	    } finally {
	        try {
	            if (br != null) br.close();
	            System.out.println("File closed");
	        } catch (IOException e) {
	            System.out.println("Close failed");
	        }
	    }
	}

	// Q22: filename from user, handle FileNotFoundException
	static void q22() {
	    Scanner sc = new Scanner(System.in);
	    System.out.print("Enter filename: ");
	    String name = sc.nextLine();
	    try (Scanner file = new Scanner(new File(name))) {
	        while (file.hasNextLine()) {
	            System.out.println(file.nextLine());
	        }
	    } catch (FileNotFoundException e) {
	        System.out.println("File not found: " + name);
	    }
	}

	// Q23: multiple custom exceptions
	static void validate(int age, int marks) throws InvalidAgeException, InvalidMarksException {
	    if (age < 18) throw new InvalidAgeException("Age below 18");
	    if (marks < 0 || marks > 100) throw new InvalidMarksException("Marks must be 0-100");
	    System.out.println("Valid");
	}
	static void q23() {
	    try {
	        validate(20, 150);
	    } catch (InvalidAgeException e) {
	        System.out.println("Age error: " + e.getMessage());
	    } catch (InvalidMarksException e) {
	        System.out.println("Marks error: " + e.getMessage());
	    }
	}

	// Q24: reliability and flow control
	static void q24() {
	    String[] values = {"10", "abc", "5"};
	    for (String v : values) {
	        try {
	            System.out.println("100 / " + v + " = " + (100 / Integer.parseInt(v)));
	        } catch (NumberFormatException e) {
	            System.out.println("Skipping invalid value: " + v);
	        }
	    }
	    System.out.println("Program continues without crashing");
	}

	// Q25: throw vs throws
	static void checkNumber(int n) {                 // throw: actually throws the exception
	    if (n < 0) throw new IllegalArgumentException("Negative number");
	}
	static void readData() throws IOException {      // throws: only declares it may happen
	    throw new IOException("Cannot read data");
	}
	static void q25() {
	    try {
	        checkNumber(-1);
	    } catch (IllegalArgumentException e) {
	        System.out.println("throw example: " + e.getMessage());
	    }
	    try {
	        readData();
	    } catch (IOException e) {
	        System.out.println("throws example: " + e.getMessage());
	    }
	}
}
