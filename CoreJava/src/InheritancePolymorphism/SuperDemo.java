package InheritancePolymorphism;

class X{
	public X() {
		System.out.println("x Constructor Called");
	}
	void display() {
		System.out.println("x Class Method");
	}
}
class Y extends X{
	public Y() {
		System.out.println("Y Constructor Called");
	}
	void display() {
		super.display();
		System.out.println("Y Class Method");
	}
}

public class SuperDemo {
	public static void main(String[] args) {
		Y y1 =new Y();
		y1.display();
	}
}
