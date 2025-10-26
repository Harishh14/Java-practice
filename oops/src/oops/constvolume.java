package oops;

public class constvolume {
	double width, height, length;

	constvolume(){

		width = height = length = 10;

	}
	
	constvolume(double w ,double h , double l){
		length = l;
		width = w;
		height=h;
	}
	
	constvolume(double len){
		
		width = height = length = len;
	}

	double volume() {
		return (width * height * length);
	}

	public static void main(String[] args) {

		constvolume vol = new constvolume();
		//normal method
		System.out.println(vol.volume());
//		System.out.println(d);

		//using parameters multiple parameters
		
//		constvolume vol = new constvolume(10.5,10.5,10.5);
//		System.out.println(vol.volume());
	
		
//		//using only single parameter
//		constvolume vol = new constvolume(10.5);
//		System.out.println(vol.volume());
		
	}

}
