package code.java.basic.exception.voter.service;

import java.time.LocalDate;
import java.time.Period;
import java.util.HashSet;
import java.util.Set;

import code.java.basic.exception.voter.Person;
import code.java.basic.exception.voter.Voter;

public class VoterService {
	private Set<Voter> voters = new HashSet<>();
	private static int  count =0 ;
	
	public void register(Person person) {
		validate(person);
		Voter voter = new Voter();
		voter.setLocation("PP");
		voter.setPerson(person);
		count++;
		voter.setCode("Code"+count);
		voters.add(voter);
		FileService.save(voter.toString());
		
	}
	public void displayVoters() {
		for(Voter voter : voters) {
			System.out.println(voter);
			
		}
	}
	private void validate(Person person) {
		if(person == null) {
			throw new RuntimeException("Person cannot be null!");
		}
		if(person.getIdCard() == null ) {
			throw new RuntimeException("dont have IdCard , cannot vote");
			
		}
		Period period = Period.between(person.getDateofbirth(), LocalDate.now());
		if(period.getYears() < 18) {
			throw new RuntimeException("Not adult,cannot vote");
			
		}
	}

}
