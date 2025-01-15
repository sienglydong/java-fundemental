package code.java.advanced;

import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class GreetingApplication {
	public static void main(String[] args) {
		
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(BeanConfig.class);
		//GreetingClient greetingClient = context.getBean(GreetingClient.class);
		//greetingClient.greet();
		
		BeanConfig beanConfig = context.getBean(BeanConfig.class);
		beanConfig.myString();
		beanConfig.myString();//although we call two time but out put will be count only 1
							// because it reuse the old one (must have @Bean) if not it will return 1 and 2;
		
		
		
		
		List<Integer> score = context.getBean(List.class);
		System.out.println(score);
		
		
	}

}
