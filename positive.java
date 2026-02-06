package practice;
import java.util.Scanner;
public class positive {
	public void check() {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter one number");
		int n=s.nextInt();
		if(n>=0) {
			System.out.println("it is positive number");
		}else {
			System.out.println("it is negative number");
		}
		
		
		
	}	
		public static void main(String[]args) {
			positive ob=new positive();
			ob.check();
		}
	
}