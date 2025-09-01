package demo;

public abstract class Dubey {
	abstract class Animal {
	    abstract void sound(); // Abstract method
	}

	class Dog extends Animal {
	    void sound() {
	        System.out.println("Bark");
	    }
	}
	public static void main(String[] args) {
        Dubey dubey = new Dubey() {}; // Anonymous subclass to instantiate abstract class

        // Creating an instance of Dog using the outer class reference
        Animal dog = dubey.new Dog();
        dog.sound(); // Output: Bark
    }
}

	
	    



