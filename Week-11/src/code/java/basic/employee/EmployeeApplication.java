package code.java.basic.employee;

import code.java.basic.Gender;

public class EmployeeApplication {

	public static void main(String[] args) {
		int numberofEmployees = 2;
		EmployeeService employeeService = new EmployeeService();
		
		Employee[] employees = employeeService.createEmployees(numberofEmployees);
		System.out.println("=========================Employee Details============================");		
		employeeService.print(employees);
		employeeService.countEmployeebyGender(employees, Gender.FEMALE);
		employeeService.countEmployeebyGender(employees, Gender.MALE);
		int i=0;
		for(Employee employee : employees) {			
			i++;
			System.out.print("BonusofEmployee"+i+":");			
			double bonusEmployee = employeeService.calculatedBonus(employee);
			System.out.println(bonusEmployee);
		}
		int j = 0;
		for(Employee employee : employees) {			
			j++;
			System.out.print("TotalSalary:"+j+":");			
			double payment = employeeService.totalSalaryEachEmployee(employee);
			System.out.println(payment);
		}					
		double totalPaymentforAllEmployees = employeeService.totalPaymentforAllEmployees(employees);
		System.out.println("TotalPaymentforAllEmployee:"+totalPaymentforAllEmployees);
					
		
		
		
		
		
	
	}

}
