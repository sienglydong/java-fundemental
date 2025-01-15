package code.java.advanced;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig2 {
	
	@Bean
	public List<Integer> Score(){
		return List.of(1,2,3,4,5,6);
		
	}

}
