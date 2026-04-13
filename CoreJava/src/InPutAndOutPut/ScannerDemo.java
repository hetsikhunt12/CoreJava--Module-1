package InPutAndOutPut;

import java.util.Scanner;

public class ScannerDemo {
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.print("Enter Your Name : ");
		String name=sc.next();
		System.out.print("Enter Your Age : ");
		int age=sc.nextInt();
		
		System.out.println("Name : "+name);
		System.out.println("Age  : "+age);
		sc.close();
		
	}
}