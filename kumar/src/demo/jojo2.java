package demo;

public class jojo2 extends jojo {
	@ Override
	public void m1() {
		System.out.println("m2 is incomplete");
		
	}
	public static void main(String[] args) {
	jojo2 j = new jojo2();
	j.m1();
	j.m2();

}
}