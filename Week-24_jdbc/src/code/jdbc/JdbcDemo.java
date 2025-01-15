package code.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;

import code.jdbc.database.service.StudentService;
import code.jdbc.database.student.Student;

public class JdbcDemo {
	private static StudentService studentService;
	private static Connection connection;
	
	public JdbcDemo() {		
		 connection = getconnection();
		 studentService = new StudentService(connection);
		 
	}
	
	
	
	public static void main(String[] args) {
		JdbcDemo demo = new JdbcDemo();
		demo.save("pheng","male",2);
		 /*
		int idtofind =10;
		Student student = studentService.findBYid(idtofind, connection);
		System.out.println(student);
		if(student != null) {
		
		//update
		student.setName("Sweetheart");
		studentService.updateStudent(student, connection);
		}*/
		/*int idtodelete =10;
		studentService.deleteStudent(idtodelete, connection);*/
		
//		List<Student> allstudent = studentService.getAllstudent();
//		System.out.println(allstudent);
		
		
		
	}
	
	private Connection getconnection() {
		try {
			Class.forName("org.postgresql.Driver");
			String url = "jdbc:postgresql://localhost/school_management";
			String user = "sieng";
			String pw = "1234";
			Connection connection = DriverManager.getConnection(url, user, pw);
			return connection;
			
		} catch (ClassNotFoundException  | SQLException e) {
			System.out.println("Driver not found!");
			e.printStackTrace();
		}
		return null;
		
	} 
	private void save(String name , String gender , int grade) {
		
		Student student = new Student(name,gender,grade);
		studentService.saveStudent(student);
	}

}
