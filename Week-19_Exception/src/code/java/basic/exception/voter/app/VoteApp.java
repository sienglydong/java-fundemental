package code.java.basic.exception.voter.app;

import java.time.LocalDate;

import code.java.basic.exception.voter.Person;
import code.java.basic.exception.voter.service.VoterService;

public class VoteApp {

	public static void main(String[] args) {
		Person person = new Person(1l, "Sieng", "male", LocalDate.of(2004, 12, 29),"Man99");
		
		VoterService voterService = new VoterService();
		try {
		voterService.register(person);
		voterService.displayVoters();
		}catch(RuntimeException e) {
			e.printStackTrace();
			
		}
		System.out.println("Complete");
		

	}

}
