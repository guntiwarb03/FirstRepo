package testPack;

public class newPara
{
	int sum;
	public void  CalAdd(int num1,int num2){
		sum=num1+num2;
		System.out.println("\nParameterised methods output is " + sum);
	}

public static void main(String[] args) {
	
	System.out.println("Start Point");
	
	newPara mp=new newPara();
	
	mp.CalAdd(100,200);
	
	System.out.println("\nEnd Point");
	}
}