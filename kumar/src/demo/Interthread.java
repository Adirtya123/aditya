package demo;

public class Interthread extends Thread {
	int sum;
	@Override
	public void run() {
		synchronized (this){
			for (int i = 0; i<= 5; i++) {
				sum = sum+i;
			}
			this.notify();
			
			
		}
	
		
	}

	public static void main(String[] args) throws Exception {
		Interthread t = new Interthread ();
		t.start();
		synchronized(t) {
			
		t.wait();
		
	
		System.out.println(t.sum);
		}
	}
	}
	
	
	
	


