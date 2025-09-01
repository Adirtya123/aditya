package demo;

public class nullpointerexception {
	public static void main(String[] arg) {
		try {
			String s= null;
			System.out.println(s.length());
		
		}
		catch 
			(NullPointerException e) {
			
			System.out.println("Exception handled" );
			System.out.println(e );
			
			
			
		}
		
	}

}
