package Constructors;

class students{
	int id;
	String name;
	
	students(){
		id=1;
		name="Hetsi";
	}
	 
	students(int i){
		id=i;
		name="mahek";
	}
	
	students(int i,String n){
		id=i;
		name=n;
	}
	void display() {
		System.out.println("ID: "+id+ ", Name: " +name);
	}
}

public class ConstructorsOverloading {
	public static void main(String[] args) {
		students s1=new students();
		students s2=new students(101);
		students s3=new students(102,"Vraj");
		
		s1.display();
		s2.display();
		s3.display();
	  }
}
