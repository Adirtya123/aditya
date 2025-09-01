package demo;

public class Mythreead extends Thread {
	public void run() {
		System.out.println(Thread.currentThread().getName() +  "-running thread priority" + Thread.currentThread().getPriority());
	}
	


public static void main(String[] args)throws Exception{
	Mythreead t = new Mythreead();
	Mythreead t1 = new Mythreead();
	Mythreead t2 = new Mythreead();
	t.setName("Aditya");
	t1.setName("Ashis");
	t2.setName("Astha");
	t.setPriority(2);
	t1.setPriority(8);
	t2.setPriority(10);
	t.start();
	t1.start();
	t2.start();
}
}
