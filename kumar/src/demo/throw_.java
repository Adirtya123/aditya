package demo;

public class throw_ {
	public static void main(String[] args) {
		int age =  -5;
		if (age < 0) {
			throw new IllegalArgumentException("age cannot be negative.");
			}
		System.out.println("age is:" + age);
	}

}
