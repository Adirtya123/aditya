package demo;

public class throwss {
	public static void main(String[] args) throws Exception{
		methodThatThrowsException();
		System.out.println("This will not be printed if an exception occurs");
		
	}
	public static void methodThatThrowsException() throws Exception{
		throw new Exception("An error occured in method that throws exception.");
	}

}
