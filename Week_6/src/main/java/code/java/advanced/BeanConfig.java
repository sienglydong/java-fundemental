package code.java.advanced;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Import(BeanConfig2.class)
@Configuration
public class BeanConfig {
	
	int counter;
	
	@Bean
	public String myString() {
		
		System.out.println(++counter);
		return "Sieng";
	}
	
	@Bean
	public GreetingService getGreetingService() {
		//return new CambodiaGreetingService();
		return new ThaiGreeting();
	}
	
	@Bean
	public GreetingClient greetingClient() {
		return new GreetingClient();
	}

}
