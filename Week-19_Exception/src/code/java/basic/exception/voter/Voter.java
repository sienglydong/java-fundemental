package code.java.basic.exception.voter;

public class Voter {
	private long Id;
	private String location;
	private Person person;
	private String code;
	
	
	
	
	
	@Override
	public String toString() {
		return "Voter [Id=" + Id + ", location=" + location + ", person=" + person + ", code=" + code + "]";
	}
	public long getId() {
		return Id;
	}
	public void setId(long id) {
		Id = id;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public Person getPerson() {
		return person;
	}
	public void setPerson(Person person) {
		this.person = person;
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	
	

}
