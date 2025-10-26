package oops;

class bank {
	double roi() {
		return 10;
	}
}

class icici extends bank {
//	double roi() {
//		return 10.5;
//	}
}
class hdfc extends bank{
	double roi() {
		return 22.5;
	}
}

public class overidng {

	public static void main(String[] args) {

		hdfc hd = new hdfc();
		
		System.out.println(hd.roi());
		hd.roi();
		
		icici ic = new icici();
		
		System.out.println(ic.roi());
		
	}

}
