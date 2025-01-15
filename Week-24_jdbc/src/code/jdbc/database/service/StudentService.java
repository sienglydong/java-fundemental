package code.jdbc.database.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import code.jdbc.database.student.Student;

public class StudentService {
	private Connection connection;
	
	public StudentService(Connection connection) {
		this.connection = connection;
	}
	
	public void saveStudent(Student student) {
		String sql = "INSERT INTO students(name,gender,grade)VALUES(?,?,?)";
		try {
			
			PreparedStatement preparedstatement = connection.prepareStatement(sql);
			preparedstatement.setString(1, student.getName());
			preparedstatement.setString(2, student.getGender());
			preparedstatement.setInt(3, student.getGrade());
			preparedstatement.executeUpdate();
			System.out.println("Insert Done");
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
		
	}
	//get one student
	public Student  findBYid(int Stuid) {
		String sql = "Select * from students where id = ?";
		try {
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
			preparedStatement.setInt(1,Stuid);
			ResultSet resultSet = preparedStatement.executeQuery();
			if(resultSet.next()) {
			
			/*int id = resultSet.getInt(1);
			String name = resultSet.getString(2);
			String gender = resultSet.getString(3);
			int grade = resultSet.getInt(4);
			
			return new Student(id, name, gender, grade);*/
				
				Student student = getStudent(resultSet);
				return student;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null ;
		
	}
	public void updateStudent(Student student) {
		int idtofind = student.getId();
		Student studenttofind = findBYid(idtofind);
		if(studenttofind != null) {
		String sql = "Update students set name = ? , gender =? , grade=? where id =?";		
		try {
			PreparedStatement  preparedstatement = connection.prepareStatement(sql);
			preparedstatement.setString(1, student.getName());
			preparedstatement.setString(2, student.getGender());
			preparedstatement.setInt(3, student.getGrade());
			preparedstatement.setInt(4, idtofind);
			preparedstatement.executeUpdate();
			System.out.println("Update Done");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}else {
		System.out.println("Student not found!");
	}
		
		
	}
	
	public void deleteStudent(int idtodelete) {
		Student studenttofind = findBYid(idtodelete);
		if(studenttofind != null) {
			String sql ="Delete from students where id=?";
			try {
				PreparedStatement  preparedstatement = connection.prepareStatement(sql);
				preparedstatement.setInt(1, idtodelete);
				preparedstatement.executeUpdate();
				System.out.println("delete Done");
			} catch (SQLException e) {
				e.printStackTrace();
			}
			
			
			
		}else {
			System.out.println("student not found with id "+ idtodelete);
		}
	}
	public List<Student> getAllstudent (){
		List<Student> students  = new ArrayList<>();
		String sql = "select * from students";
		
		try {
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
			ResultSet resultSet = preparedStatement.executeQuery();
			while(resultSet.next()) {
			Student student = getStudent(resultSet);
			students.add(student);
				
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return students;
	}
	private Student getStudent (ResultSet resultSet) throws SQLException{
		int id = resultSet.getInt(1);
		String name = resultSet.getString(2);
		String gender = resultSet.getString(3);
		int grade = resultSet.getInt(4);
		
		return new Student(id, name, gender, grade);
	}
	
//	public void save(Connection connection) {
//		
//		String sql = "INSERT INTO students(name,gender,grade)VALUES('sieng','male',2)";
//		try {
//			Statement statement = connection.createStatement();
//		    statement.executeUpdate(sql);
//		    System.out.println("Insert Done");
//		} catch (SQLException e) {
//			e.printStackTrace();
//		}
//		
//	}
}
