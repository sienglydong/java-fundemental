package code.java.beanlifecycle;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

import org.springframework.stereotype.Component;

@Component
public class Subject {
	
	//@PostConstruct
	public void init() {
		System.out.println("Subject Created");
	}
	
	//@PreDestroy
	public void clean() {
		System.out.println("Subject Destroy");
	}
	
	public void display() {
		System.out.println("already");
	}
}
