package Classesandobject;

public class constructor {
	String sname;
	int age;
	
    constructor()
    {
		sname="Hetsi";
		age=21;
	}
	constructor(String s,int a)
	{
		sname=s;
		age=a;
	}
	
	void display() 
	{
	    System.out.println("Your Name Is "+ sname +" And Your Age "+ age);
	}
	
	public static void main(String[] args) {
		constructor c=new constructor();
		constructor c1=new constructor("Mahek",22);
		c.display();
		c1.display();
	}
}
