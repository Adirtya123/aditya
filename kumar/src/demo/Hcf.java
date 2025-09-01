package demo;
import java.util.Scanner;

public class Hcf {
	

	    // Method to find HCF using Euclidean Algorithm
	    public static int findHCF(int a, int b) {
	        while (b != 0) {
	            int temp = b;
	            b = a % b;
	            a = temp;
	        }
	        return a;
	    }

	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        // Taking input from the user
	        System.out.print("Enter the first number: ");
	        int num1 = scanner.nextInt();

	        System.out.print("Enter the second number: ");
	        int num2 = scanner.nextInt();

	        // Calling the HCF method
	        int hcf = findHCF(num1, num2);

	        // Displaying the result
	        System.out.println("The HCF of " + num1 + " and " + num2 + " is: " + hcf);
	        
	        scanner.close();
	    }
	}


}
