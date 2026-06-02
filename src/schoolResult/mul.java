package schoolResult;

import testPack.Addition;

import Login.changeUser;

import Reg.expectedResult;

public class mul{
	
	
	public static void main(String[] args) {
		
		Addition ad = new Addition();
		 System.out.println("Check method output\n");
		 
		 ad.calculationNew(60, 4);
		 
		 System.out.println("\nGive new input and check output\n");
		 
		 ad.calculationNew(120, 40);
		 
		 changeUser cu = new changeUser();
		 
		 cu.display();
		 
		 expectedResult ex = new expectedResult();
		 
		 ex.Age(50, 20);
		
	}
}