package assignment4;


	class Manager extends Employee {
		  Manager(String employeeName, int salary){
		  
		  super(employeeName,salary);
		  }
		
		void caluculateBonus(int salary) {
			
			double bonus = 0.01*salary;
			System.out.println(employeeName+"(Manager)bonus :"+bonus);
			
		}

}
