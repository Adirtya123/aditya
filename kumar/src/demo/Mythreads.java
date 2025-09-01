package demo;

public class Mythreads extends Thread {
	public  void run() {
		for (int i = 0; i <=10; i++) {
		System.out.println("Mythread class");
		}
	
	}

public static void main(String[] arg) {
	Mythreads t = new Mythreads();
	t.start();
	for (int i =0; i <=10; i++) {
	System.out.println(" class");
	
}
	}
}
