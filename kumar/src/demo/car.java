package demo;

public class car implements engine {
	
	public void start() {
		System.out.println("car engine started");
		}
	public void stop() {
		System.out.println("car engine stopped");
	}
	public static void main(String[] args.) {
		car e = new  car();
	
		e.start();
		e.stop();
	}

}
