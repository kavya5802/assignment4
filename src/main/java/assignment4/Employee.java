package assignment4;


	public class Employee {



		String employeeName;
		int salary;
		
		Employee(String employeeName, int salary){
			this.employeeName =employeeName;
			this.salary =salary;
		}
		
		
		void caluculateBonus(int salary) {
			double bonus =0.05*salary ;
			System.out.println(employeeName+"(employee)bonus :"+bonus);
			
		}
	}
	  


