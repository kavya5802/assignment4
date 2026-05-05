package assignment4;

	class Developer extends Employee{
		   Developer(String employeeName, int salary){
		   super(employeeName,salary);
		   }
		 
		  void caluculateBonus(int salary) {
				
				double bonus= 0.07*salary;
				System.out.println(employeeName+"(Developer)bonus :"+bonus);
				
			}

}
