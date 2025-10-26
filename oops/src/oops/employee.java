package oops;

public class employee {

	int eid;
	String ename;
	int salary;
	String job;
	
	 void display(){
//		System.out.println(eid);
//		System.out.println(ename);
//		System.out.println(salary);
//		System.out.println(job);
		 System.out.println(eid+"   "+ename+"   "+job+"   "+salary);
	}
	
	
	public static void main(String[] args) {
		 
		employee emp1 = new employee();
		emp1.eid=1001;
		emp1.salary=15000;
		emp1.job="manager";
		emp1.ename="harish";
		emp1.display();
		
		employee emp2 = new employee();
		emp1.eid=1002;
		emp1.salary=19000;
		emp1.job="s-manager";
		emp1.ename="Rishi";
		emp1.display();
		
		
		
	}

}
