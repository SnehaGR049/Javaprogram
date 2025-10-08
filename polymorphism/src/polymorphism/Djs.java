package polymorphism;

public class Djs {
	public static void printHelloworld() {
		System.out.println("Hello world");
	} //static method
	
	//non static method
	public void prints() {
		System.out.println("hi");
	}
	public static void main(String[] args) {
		Djs d1= new Djs();
		printHelloworld();
		d1.prints();
	}
}
