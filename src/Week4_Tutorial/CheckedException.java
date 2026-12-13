package Week4_Tutorial;
import java.io.*;

public class CheckedException {
	public static void main(String[] args) {
		try {
			FileReader fr = new FileReader("abc.txt");
			System.out.print("File opened successfully");
			fr.close();
		} catch (FileNotFoundException e) {
//			e.printStackTrace();
			System.out.print("File not found.");
		}
	}
}
