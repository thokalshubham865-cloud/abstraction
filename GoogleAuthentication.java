package abstraction;

public class GoogleAuthentication implements Authentication {
	
	
	@Override
	public void login() {
		System.out.println("Login successful in Google");
	}
	
	@Override
	public void logout() {
		System.out.println("Logout successfully");
	}
	

}
