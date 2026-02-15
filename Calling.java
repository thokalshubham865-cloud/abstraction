package abstraction;

public class Calling {
	
	public static void main(String[] args) {
		
		StreamingApp st;
		st = new AmazonPrime();
		st.playContent();
		
    System.out.println();
    MetaApp m;
    m = new Facebook();
	m.login("vikrant@gmail.com", "vikrant@123");
	m.logout();
	System.out.println();
	
	System.out.println();
	PaymentApp py;
	py = new Googlepay();
	py.pay();
	Googlepay gp = new Googlepay();
	gp.checkBalance();
			
	Authentication auth;
	auth = new GoogleAuthentication();
	auth.login();
	auth.login();
	
	System.out.println();
	st = new Hotstar();
	st.playContent();
	st = new Netflix();
	st.playContent();
	
	System.out.println();
	py = new Paytm();
	py.pay();
	Paytm pt = new Paytm();
	pt.checkBalance();
	
	System.out.println();
	Authentication insta;
	insta = new InstagramAuthentication();
	insta.login();
	insta.logout();
	
	Grandfather grand;
	grand = new Son();
	grand.grandFatherInfo();
	grand.age(1);
	
	System.out.println();
	Father fh;
	fh = new Son();
	fh.FatherInfo();
	fh.age();
	
	System.out.println();
	Son s = new Son();
	s.sonInfo();
	
	
	
	
		
		
		
		
	}

}
