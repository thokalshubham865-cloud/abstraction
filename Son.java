package abstraction;

public class Son implements Grandfather,Father {
	
	@Override
	public void FatherInfo() {
		System.out.println("Hellow I am Father of Vijay");
		
	}
	
	@Override
	public void grandFatherInfo() {
		System.out.println("Hellow I am Grandfather of Vijay");
		
	}
	
	public void sonInfo() {
	System.out.println("Hi I am Vijay");

}
	
	@Override
	public void age() {
		System.out.println("Age of GrandFather is : 86");
		
	}
	
	@Override
	public void age(int a) {
		System.out.println("Age of Father is : 67");
		
	}
	
}
