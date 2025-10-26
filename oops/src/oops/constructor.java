package oops;

public class constructor {

	int sid;
	String sname;
	char grade;
	
	void printst() {
		System.out.println(sid+"  "+sname+"  "+grade);
	}
	
	void setdata(int x ,String y,char z) {
		
		sid = x;
		sname=y;
		grade =z;
		
	}
	
	//constructor approach to assign the data into objects 
	
//	constructor(int id,String name,char gr){
//		
//		sid =id;
//		sname = name;
//		grade = gr;
//		
//	}
	
	public static void main(String[] args) {
		
	constructor st = new constructor();	
	//basic method using names of objects.
	st.sid=421;
	st.sname="meenu";
	st.grade='a';
	st.printst();

	//second approach using parameters()
	st.setdata(420, "Himanshu", 'A');
	st.printst();
		
		
//		constructor test = new constructor(100,"Hemant",'A');
//		test.printst();
		
		
	}

}
