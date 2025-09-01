package demo;

public class encapsulation {
	private int i;
	private String s;
	private int getI() {
		return i;
		}
	private void setI(int i) {
		this.i =i;
		}
	private String getS() {
		return s;
	}
	private void setS(String s) {
		
	this.s = s;
}
public static void main(String[] args) {
	encapsulation e = new encapsulation();
	e.setI(110);
	e.setS("java");
System.out.println(e.getI());
System.out.println(e.getS());
}
	
}