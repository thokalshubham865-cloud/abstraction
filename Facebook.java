package abstraction;

public class Facebook implements MetaApp {
	
	@Override
	public void login(String username, String password) {
		if(username =="vikrant@gmail.com" && password =="vikrant@123") {
			
			System.out.println("Entered successfuly in Facebook");
		}
		else {
			System.out.println("Invalid Credentials");
		}
	}

	@Override
	public void logout() {
		System.out.println("Logout successfuly done...! from facebook");
		
	}
	
}
