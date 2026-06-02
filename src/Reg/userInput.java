package Reg;

import java.util.Scanner;

public class userInput {
	 int n1,n2,n3,n4,sum;
	 
	 public void takeFromUser() {
		 
		 Scanner sc = new Scanner(System.in);
			
	        System.out.println("Enter your n1 :");
	        
	        n1 = sc.nextInt();
	        
	        System.out.println("Enter your n2 :");
	        n2 = sc.nextInt();
	        
	        sum = n1 + n2;

	        System.out.println("Addition of numbers is "+sum);
		 
	 }
	
	public static void main(String[] args) {

		userInput ui = new userInput();
		
		ui.takeFromUser();
	}
}
