package oops;

public class waystostore {
	
	int sid;
	String sname;
	char grade;
	
	void display() {
		System.out.println(sid+"   "+sname+"   "+grade);
		
	}
	
	void setdata(int id, String name,char gr) {
		
		sid =id;
		sname = name;
		grade = gr;
		
	}

}
