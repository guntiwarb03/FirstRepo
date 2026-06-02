package Login;

	public class changeUser{
		
		
			private int marks = 90;
			 
			private int pass = 60;
			
			private int sum;
			
			public void display(){
				
				sum = marks + pass;
				
				System.out.println("\nMarks above "+ pass + " is good result\n"  + sum);
			}
			
			public static void main(String[] args) {
				
				changeUser cu = new changeUser();
				cu.display();
				
				System.out.println(cu.marks);
			}
		}
	