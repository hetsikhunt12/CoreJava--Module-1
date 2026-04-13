package Classesandobject;

public class encapsulation {
	private String name;
	private int age;
	 public void setName(String n) {
	        name = n;
	    }
	    public void setAge(int a) {
	        age = a;
	    }
	    public String getName() {
	        return name;
	    }
	    public int getAge() {
	        return age;
	    }

	public static void main(String[] args) {
		encapsulation e=new encapsulation();
		e.setName("Hetsi");
		e.setAge(21);
		System.out.println("Name: " + e.getName());
	    System.out.println("Age: " + e.getAge());
	} 
}


