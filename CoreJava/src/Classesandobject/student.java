package Classesandobject;

public class student {
	String name;
	int age;
		
	void display() {
		System.out.println("Your Name: "+name);
		System.out.println("Your Age: "+age);
	}
 public static void main(String[] args) {
	student s=new student();
	s.name="Hetsi";
	s.age= 21;
	s.display();
	
  }
}
