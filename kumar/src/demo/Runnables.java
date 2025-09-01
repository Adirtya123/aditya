package demo;

public class Runnables implements Runnable {

		
			public  void run() {
				for (int i = 0; i <=10; i++) {
				System.out.println("Mythread class");
				}
			
			}
			public static void main(String[] arg) {
				Runnables r = new Runnables();
				Thread t = new Thread(r);
				t.start();
				for (int i = 0; i <=10; i++) {
					System.out.println(" classing");
				}
				
				
			}
		
		

	}



