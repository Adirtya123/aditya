package demo;
interface Greeting{
	void sayhello();
}

public class Lambda {
	public static void main(String[] args) {
		Greeting greet = () -> System.out.println("hello world!");
				greet.sayhello();
	}

}
