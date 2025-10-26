package oops;

public class encapsulation {
	
	private int sid;
	private String sname;
	private char grade;
	
	
	public void setSid(int sid) {
		this.sid = sid;
	}
	public void getSid() {
		 System.out.println(sid);
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public char getGrade() {
		return grade;
	}
	public void setGrade(char grade) {
		this.grade = grade;
	}
	
//	void setdata(int sid, String sname, char gr) {
//		this.sid = sid;
//		this.sname = sname;
//		grade = gr;
//	}
//	void getdata() {
//		System.out.println(sid+" "+sname+" "+grade);
//	}
	
	}
