package abstraction;

public class Googlepay implements PaymentApp{
	
	
	@Override
	public void pay() {
		System.out.println("payment is done through Googlepay");
	}
	
	public void checkBalance() {
		System.out.println("Remaning balance in googlepay is 700");
	}

}
