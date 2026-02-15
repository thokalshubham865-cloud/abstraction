package abstraction;

public class InstagramAuthentication implements Authentication {
	
	@Override
	public void login() {
		System.out.println("Login Succesfull in instagram");
	}
	
	@Override
	public void logout() {
		System.out.println("Logout succesfully from Instagram");
		
	}

}
