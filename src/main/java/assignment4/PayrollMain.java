package assignment4;


public class PayrollMain {

		public static void main(String[] args) {
			Employee emp =new Employee("kavya",21000);
			Manager mnr = new Manager("nirmla",70000);
			Developer dp =new Developer("ram",35000);
			
			emp.caluculateBonus(21000);
			dp.caluculateBonus(35000);
			mnr.caluculateBonus(70000);
			
			
			
		}

	}


