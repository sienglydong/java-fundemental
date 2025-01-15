package code.java.beanlifecycle;

import java.util.Arrays;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope(value = BeanDefinition.SCOPE_PROTOTYPE)
public class Student {
	
	@Autowired
	private String[] colorss;
	//private Subject subject;
	
	public void displaycolor() {
		System.out.println(Arrays.toString(colorss));
	}
	
	@PostConstruct
	public void setup() {
		System.out.println("Student created");
	}
	
	@PreDestroy
	public void clear() {
		System.out.println("Student destroyed");
	}
	
//	public void show() {
//		subject.display();
//	}

}
 