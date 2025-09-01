package demo;

public class trry_catch {
	public static void main(String[] args) {
		System.out.println("start");
		try {
			System.out.println(10/0);	
		} 
		catch(ArithmeticException e) {
			System.out.println("exception handled");	
		}
		System.out.println("end");
	}

}