package Oops;

class A1{
	void show(){
		System.out.println("Show A1");
	}
}
class A2 extends A1{
	void show() {
		super.show();
		System.out.println("Show A2");
	}
}
class A3 extends A2{
	void show() {
		super.show();
		System.out.println("Show A3");
	}
}

public class Overriding {
	public static void main(String[] args) {
		A3 a3 = new A3();
		a3.show();
	}
}
