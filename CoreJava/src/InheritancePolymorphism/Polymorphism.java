package InheritancePolymorphism;

class P{
	void show() {
		System.out.println("P is Show");
	}
}
class Q extends P{
	void show() {
		System.out.println("Q is Show");
	}
}
class R extends P{
	void show() {
		System.out.println("R is Show");
	}
}
public class Polymorphism {
	public static void main(String[] args) {
		P x;
		x =new Q();
		x.show();
		x=new R();
		x.show();
	}
}
