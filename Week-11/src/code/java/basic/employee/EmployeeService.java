package code.java.basic.employee;

import code.java.basic.Gender;


public class EmployeeService {	
	
	public double totalPaymentforAllEmployees(Employee[] employees) {
		double total = 0.0;
		for(Employee employee : employees) {
			
			total += employee.getSalary()+calculatedBonus(employee);
		}
		return total;
	}
	public void print(Employee[] employees) {
		for(Employee employee : employees) {
			System.out.println(employee.toString());
			
		}
		
	}		

	
	public double totalSalaryEachEmployee(Employee employee) {
		double payment = employee.getSalary()+calculatedBonus(employee);
		return payment;		
		
	}
	
	public double calculatedBonus(Employee employee) {
		double bonus =0.0;
		switch(employee.getEmployeeType()) {
		case FULLTIME: bonus = employee.getSalary() * 0.05;break;
		case PARTTIME: bonus = employee.getSalary() * 0.03;break;
		case INTERSHIP: bonus = employee.getSalary() * 0.02;break;
		}
		return bonus;		
	}
	
	
	public int countEmployeebyGender(Employee[] employees , Gender gender) {
		int total=0;
		for(Employee employee : employees) {
			if(employee.getGender()== gender) {
				total++;
				//flexible
			}
			
		}
		return total;
		
		
	}
	/*public int countEmployeebyGender(Employee[] employees ) {
		int total=0;
		for(Employee employee : employees) {
			if(employee.getGender()== Gender.Female) {
				total++;
				//not flexible
			}
			
		}
		return total;
		
		
	}*/
	public Employee[] createEmployees (int n ) {
		Employee[] employees = new Employee[n];
		
		for(int i = 0 ; i < n ; i++) {
			System.out.println("Employee"+(i+1));
			employees[i]= createEmployee();			
		}
		
		return employees;
		
	}
	public Employee createEmployee () {
		int id = Utils.getInt("Please Input Your Id:");
		String name = Utils.getString("Please Input Your Name:");
		Gender gender = Utils.getSex("Please Input Your Gender:");
		double salary = Utils.getDouble("Please Input Your Salary:");
		EmployeeType employeeType = Utils.getTypeofEmployee("Please Input Type:");
		
		Employee employee = new Employee(id,name, gender, salary, employeeType);
		
		return employee;		
		
	}

}
