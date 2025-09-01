package demo;

public class code {
	private int i;
	private String s;
	private int get I() {
		return i;
	}
	private void set (int i) {
		this.i = i;
	}
	private String get S() {
		return s;
	}
	private void set (String s) {
		this.s = s;
	}
	public static void main(String[] args) {
		Code c = new code();
		C.set I(10);
		C.set S(Aditya);
		System.out.println(C.getI());
	C
	}
	

}
interfce Greeting {
	void sayhello();
	
}
public class Lambda example{
	public static void main(String[] args) {
	Greeting greet = ()->System.out.println("Hello world");
	greet.sayhello
	}
}
interfce Calculator {
	int add (int a, b);
	}
public class Lambda example{
	public static void main(String[] args) {
Calculator sum =(a,b)-> a+b;
System.out.println("sum.add (10,5)");
	}
	public class mythread extends Threadpriority{
		public void run() {
			System.out.println(Thread.currentThread().getName +"running Thread priority"Thread.currentThread().getPriority());
		}
		}
	public class test{
		public static void main(String[] args) {
			Mythread t = new Mythread();
			Mythread t1 = new Mythread();
			Mythread t2 = new Mythread();
            t.setName(ashis);
            t1.setName( aditya );
            t2.setName(chy.);
            t.setpriority(2);
            t.setpriority(6);
            t.setpriority(7);
            t.start();
            t1.start();
            t2.start();
		
		}
	}
	public class  test{
		public static void main(String[] args) {
			Mythread t = new Mythread();
			Thread t1 =  new Thread(()-> {
				for(int i =0; i<=5; i++) {
					t.increment();
				}
			});
			
			Thread t2 =  new Thread(()-> {
				for(int i =0; i<=5; i++) {
					t.increment();
					
				}
			});
			
			t.increment();	
			t1.start();
			
			t2.start();
		}
	}
			public class mythread{
				int count = 0;
				synchronised void increment() {
					count++
					System.out.println(count);
				}
				
				
			}
		}
public class ThreadGroup {
	public static void main(String[] args) throws interruptedException {
		Myrunnable myrunnable = new Myrunnable();
		ThreadGroup tg = new ThreadGroup("Grouop A")
			
				Thread t1 = new Thread(tg , myrunnable, "thread1");
				Thread t2 = new Thread(tg ,myrunnable, "thread2");
			    Thread t3= new Thread(tg, myrunnable, "thread3");
                t1.start();
                t2.start();
                t3.start();
	String thread group name = tg.getName();
	
	System.out.println( threadGroupName);
	
	}
	
	
	
}
		
	
	
	




