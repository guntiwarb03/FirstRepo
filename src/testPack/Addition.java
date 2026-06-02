package testPack;

public class Addition{
	int kk;
	public void calculationNew(int num1, int num2) {
		
		kk = num1 * num2;
		
		System.out.println("Calculation of values as per requirenment is "+kk);
	}
	
	public static void main(String[] args) {
		
		System.out.println("\nStart of program");
		
		Addition ad = new Addition();
		
		ad.calculationNew(75, 3);
		ad.calculationNew(15, 3);
		
		
		System.out.println("\nEnd of program");
	}
}