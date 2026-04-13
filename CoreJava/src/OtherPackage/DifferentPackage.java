package OtherPackage;

import Package.MyClass;

public class DifferentPackage {
	public static void main(String[] args) {
		 MyClass m2 = new MyClass();
		 m2.publicMethod();
//		 m2.protectedMethod();
//		 m2.defaultMethod();
//		 m2.privateMethod();
	}
}
