package demo;

public class mains {
	public static void main(String[] arg) {
		mythread t= new mythread();
		t.start();
		for(int i=0; i<=10; i++) {
			System.out.println("main thread class");
		}
	}

}
