package Constructors;

class Box{
	String sname;
	int age;
	
Box(String s,int a){
	sname=s;
	age=a;
 }

void display() {
	System.out.println("Name: "+sname);
	System.out.println("Age: "+age);
  }
}

public class Parameterized {
	public static void main(String[] args) {
		Box b1=new Box("Hetsi",21);
		b1.display();
	}
}
