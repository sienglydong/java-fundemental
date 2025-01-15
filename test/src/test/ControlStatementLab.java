package test;

import java.util.Scanner;

public class ControlStatementLab {

	public static void main() {
		
		
		double defaultSalary = 350;
		int defaultHours = 150;
		double salary ;
		double extraTime;
		double extraTime1;
		double bonusSalary=0;
		boolean holidayHours = false;
		double extraHoli;		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Please enter your Name:");
		String employeeName = scanner.nextLine() ;
		System.out.println("Holiday Hours:");
		double holiHours = scanner.nextDouble();
		if(holiHours>0) {
			holidayHours = true;
		}
		System.out.println("Please enter your workHours:");
		double workHours = scanner.nextDouble();
		
		if(workHours == defaultHours) {
			
			if(holidayHours) {
				extraHoli = holiHours;
				salary = defaultSalary + (extraHoli*7);
				System.out.println("employee's name:"+employeeName);
				System.out.println("holiday-Hours:"+holiHours+"h");
				System.out.println("Work-Hours:"+workHours+"h");
				System.out.println("Bonus-Salary:"+bonusSalary +"$");				
				System.out.println("Total-Salary:"+salary+"$");
			}else {
				salary = defaultSalary ;
				System.out.println("employee's name:"+employeeName);
				System.out.println("holiday-Hours:"+holiHours+"h");
				System.out.println("Work-Hours:"+workHours+"h");
				System.out.println("Bonus-Salary:"+bonusSalary +"$");				
				System.out.println("Total-Salary:"+salary+"$");
			}
			
			 
			
		}else if(workHours>=151 && workHours <=170) {
			if(holidayHours) {
				extraHoli = holiHours;
				extraTime = workHours - defaultHours;
				bonusSalary = (extraTime*3);
				salary = defaultSalary + bonusSalary+(extraHoli*7);
				System.out.println("employee's name:"+employeeName);
				System.out.println("holiday-Hours:"+holiHours+"h");
				System.out.println("Work-Hours:"+workHours+"h");
				System.out.println("Bonus-Salary:"+bonusSalary +"$");
				System.out.println("Extra-Time:"+extraTime +"h");
				
				System.out.println("Default-Salary:"+defaultSalary +"$");
				System.out.println("Total-Salary:"+salary+"$");
			}else {
				extraTime = workHours - defaultHours;
				 bonusSalary = (extraTime*3);
				 salary = defaultSalary + bonusSalary;
			 
			 	System.out.println("employee's name:"+employeeName);
				System.out.println("holiday-Hours:"+holiHours+"h");
				System.out.println("Work-Hours:"+workHours+"h");
				System.out.println("Bonus-Salary:"+bonusSalary +"$");
				System.out.println("Extra-Time:"+extraTime +"h");
				
				System.out.println("Default-Salary:"+defaultSalary +"$");
				System.out.println("Total-Salary:"+salary+"$");
			}
			
			
			 
			
		}else if(workHours>170) {
			if(holidayHours) {
				extraHoli = holiHours;
				extraTime=20;
				extraTime1 = workHours - defaultHours - extraTime;
				bonusSalary = (extraTime*3)+ (extraTime1*5);
				salary = defaultSalary + bonusSalary + (extraHoli*7) ;
				System.out.println("employee's name:"+employeeName);
				System.out.println("holiday-Hours:"+holiHours+"h");
				System.out.println("Work-Hours:"+workHours+"h");
				System.out.println("Bonus-Salary:"+bonusSalary +"$");
				System.out.println("Extra-Time:"+extraTime +"h");
				System.out.println("Extra-Time1:"+extraTime1 +"h");
				
				System.out.println("Default-Salary:"+defaultSalary +"$");
				System.out.println("Total-Salary:"+salary+"$");

			}else {
				extraTime=20;
				extraTime1 = workHours - defaultHours - extraTime;
				bonusSalary = (extraTime*3)+ (extraTime1*5);
				salary = defaultSalary + bonusSalary;
				System.out.println("employee's name:"+employeeName);
				System.out.println("holiday-Hours:"+holiHours+"h");
				System.out.println("Work-Hours:"+workHours+"h");
				System.out.println("Bonus-Salary:"+bonusSalary +"$");
				System.out.println("Extra-Time:"+extraTime +"h");
				System.out.println("Extra-Time1:"+extraTime1 +"h");
				
				System.out.println("Default-Salary:"+defaultSalary +"$");
				System.out.println("Total-Salary:"+salary+"$");
			}
			 
		}else if(workHours<defaultHours) {
			if(holidayHours) {
				extraHoli = holiHours;
				double missedTime = defaultHours - workHours;
				double salaryDeduct = (missedTime*5);
				salary = defaultSalary - salaryDeduct;
				System.out.println("employee's name:"+employeeName);
				System.out.println("holiday-Hours:"+holiHours+"h");
				System.out.println("Work-Hours:"+workHours+"h");
				System.out.println("Missed-Time:"+ missedTime +"h");
				System.out.println("Salary-Deduct:"+ salaryDeduct +"$");
				System.out.println("Default-Salary:"+defaultSalary +"$");
				System.out.println("Total-Salary:"+salary+"$");
					

			}else {
				double missedTime = defaultHours - workHours;
				double salaryDeduct = (missedTime*5);
				salary = defaultSalary - salaryDeduct;
				System.out.println("employee's name:"+employeeName);
				System.out.println("holiday-Hours:"+holiHours+"h");
				System.out.println("Work-Hours:"+workHours+"h");
				System.out.println("Missed-Time:"+ missedTime +"h");
				System.out.println("Salary-Deduct:"+ salaryDeduct +"$");
				System.out.println("Default-Salary:"+defaultSalary +"$");
				System.out.println("Total-Salary:"+salary+"$");
				
			}
			
		}		
		

	}
	

}
