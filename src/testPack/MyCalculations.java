package testPack;

public class MyCalculations {
	
	int num1 = 100;
	int num2 = 50;
	int num3 = 15;
	int num4 = 3;
	int sum;
	int sub;
	int mul;
	int div;
	
	
	public void add() {
		sum = num1 + num2;
		System.out.println("\nAddition of number is equal to " + sum);
	}
	
	public void sub() {
		sub = num1 - num2;
		System.out.println("\nSubstraction of number is equal to " + sub);
	}
	
	public void multi() {
		mul = num3 * num4;
		System.out.println("\nMultiplication result is " + mul);
	}
	
	public void division() {
		div = num3 /num4;
		System.out.println("\nDivision of number is " + div);
	}
	
	public static void main(String[] args) {
		
		System.out.println("Start Point of program");
		
		MyCalculations mc = new MyCalculations();
		
		mc.add();
		mc.sub();
		mc.multi();
		mc.division();
		System.out.println("\nEnd Point of program");

	}

}
