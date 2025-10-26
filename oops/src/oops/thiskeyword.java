package oops;

public class thiskeyword {
	
	int x , y;
	
	void main(int x,int y) {
		
		this.x=x;
		this.y=y;
			}
	
	void pr() {
		System.out.println(x);
		System.out.println(y);
	}

	public static void main(String[] args) {
		 
		thiskeyword k = new thiskeyword();
		
		k.main(12, 15);
		k.pr();

	}

}
