package shinde;

public class student {
	int id;
	String name;
	
	student(int id, String name){
		
		
		this.id= id;
		this.name= name;
				
	}
	void display () {
		System.out.println("Student Id "+id);
		System.out.println("Student name "+name);
		
	}
	String getName() {
		return name;
	}
	public static void main(String args[]) {
		student s1=new student(101,"meenal");
		s1.display();
		
		String studentName= s1.getName();
		
		System.out.println("Returned Name:"+studentName);
		
	}

}
