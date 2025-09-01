package demo;

public class overriding1 extends overriding{
	@Override
	public void bike() {
		System.out.println("a boy is driving bike");
	}
	public static void main(String[] arg) {
		overriding o = new overriding();
		o.bike();
		
	}

}
