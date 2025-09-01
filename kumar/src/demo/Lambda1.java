package demo;
interface Calculator{
	int add(int a , int b);
	
}

public class Lambda1 {
	public static void main(String[] args) {
		Calculator calculate = (a,b) -> a+b;
		System.out.println( calculate.add(10, 15));
	}

}
