package Reg;

public class expectedResult{
	
	public int Age(int n1, int n2){
		int sum = n1 + n2;
		
		System.out.println("Voting age is"+ sum);
		
		return sum;
		
	}
	
	public static void main(String[] args) {
		
		//System.out.println("Check, only if data type of method and retun variable data type is same");
		
		expectedResult er = new expectedResult();
		er.Age(1, 19);
		
		
	
	}
}