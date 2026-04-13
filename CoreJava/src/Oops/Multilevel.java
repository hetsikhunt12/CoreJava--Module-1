package Oops;

import java.util.Scanner;

class P{
	 int p;
	 void getP() {
		 Scanner sc =new Scanner(System.in);
		 System.out.print("Enter Your P: ");
		 p=sc.nextInt();
	 }
	 void putP() {
		 System.out.println("P: "+p);
	 }
 }
 class Q extends P{
	 int q;
	 void getQ() {
		 Scanner sc =new Scanner(System.in);
		 System.out.print("Enter Your Q: ");
		 q=sc.nextInt();
	 }
	 void putQ() {
		 System.out.println("Q: "+q);
	 }
 }
 class R extends Q{
	 int r;
	 void getR() {
		 Scanner sc =new Scanner(System.in);
		 System.out.print("Enter Your R: ");
		 r=sc.nextInt();
	 }
	 void putR() {
		 System.out.println("R: "+r);
	 }
 }
public class Multilevel {
	public static void main(String[] args) {
		R r1=new R();
		r1.getP();
		r1.getQ();
		r1.getR();
		
		r1.putP();
		r1.putQ();
		r1.putR();
	}

  
}
