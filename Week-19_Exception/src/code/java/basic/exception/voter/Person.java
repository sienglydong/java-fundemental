package code.java.basic.exception.voter;

import java.time.LocalDate;

public class Person {
	private long Id;
	private String name;
	private String gender;
	private LocalDate dateofbirth ;
	private String IdCard;
	
	
	
	public Person(long id, String name, String gender, LocalDate dateofbirth, String idCard) {
		super();
		Id = id;
		this.name = name;
		this.gender = gender;
		this.dateofbirth = dateofbirth;
		IdCard = idCard;
	}
	
	
	public long getId() {
		return Id;
	}
	public void setId(long id) {
		Id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public LocalDate getDateofbirth() {
		return dateofbirth;
	}
	public void setDateofbirth(LocalDate dateofbirth) {
		this.dateofbirth = dateofbirth;
	}
	public String getIdCard() {
		return IdCard;
	}
	public void setIdCard(String idCard) {
		IdCard = idCard;
	}
	
	

}
