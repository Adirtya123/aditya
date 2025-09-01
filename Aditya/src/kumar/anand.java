package kumar;

public class anand {
	int i=200;
	String sn="sql";
	public  void m3() {
		System.out.println("m3() is non static type");
	}
	public void m4() {
		System.out.println("m4() is non static type");
		
	}
	public static void main(String[] args) {
		krishi k=new krishi();
		anand a=new anand();

		k.m1();
		k.m2();
		System.out.println(k.i);
		System.out.println(k.s);
		a.m4();
		a.m3();
		System.out.println(a.i);
		System.out.println(a.sn);
		
}


}
