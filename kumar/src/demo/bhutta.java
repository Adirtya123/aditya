package demo;

public class bhutta {
	String name;
	int age;
	public void printInfo(String name) {
		System.out.println(name);	
	}
	public void printInfo(int age) {
		System.out.println(age);	
	}
	public void printInfo(String name, int age) {
		
		System.out.println(name+ " " + age);	
	}
}
class Oops{
	public static void main(String[] args) {
	bhutta b = new bhutta();
	b.name = "aditya";
	b.age = 24;
	}
	
}
