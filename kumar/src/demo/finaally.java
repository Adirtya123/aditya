package demo;

public class finaally {
	public static void main(String[] args) {
		try {
			int result = 10/0;
		}
		catch(ArithmeticException e) {
		System.out.println("exception caught" + e.getMessage());
		}finally {
			System.out.println("this will be exceuted");
			
		}
		
	}
	

}
