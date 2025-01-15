package code.java.advanced;

import org.springframework.beans.factory.annotation.Autowired;

public class GreetingClient {
	@Autowired
	private GreetingService greetingService;
	
	public void greet() {
		greetingService.sayHello();
	}
	

}
