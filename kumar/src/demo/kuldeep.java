package demo;

public class kuldeep {
	public static  int m1(int i) {
		System.out.println("hello mr. kuldeep");
		return i;

	}
	public static void m1(int i , String s) {
		System.out.println("hello progrmmer");
	
	}
	public static String m1(String s , int i){
		System.out.println("hello coder");
		return s;
	}
	public static void main(String[] args) {
		kuldeep k = new kuldeep();
		k.m1(10);
		
		k.m1("coder", 10);
		
	
	}

}
