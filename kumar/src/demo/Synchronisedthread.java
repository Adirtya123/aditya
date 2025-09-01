package demo;

public class Synchronisedthread {
	public static void main(String[] args)throws Exception{
		MyThread t = new MyThread();
	Thread t1 = new Thread(()->{
		for (int i = 0; i<=5; i++){
			t.increment();
		}
	});
			Thread t2 = new Thread(()->{
				for (int i = 0; i<=5; i++){
					t.increment();
				}
				});
			t.increment();
	t1.start();
	t2.start();
	}
}
	
	 class MyThread {
	
	int count = 0 ;
	synchronized void increment() {
		count++ ;
		System.out.println(count);
		
	
	
	}
			
		
		
	

}
