package code.java.beanlifecycle;

import java.util.Arrays;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

	public static void main(String[] args) {
		
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(BeanConfig.class);
		
		String[] beans = context.getBeanDefinitionNames();
		Arrays.stream(beans)
		.filter(n -> !n.contains("org"))
		.forEach(System.out::println);
		
		Student student = context.getBean(Student.class);
		student.displaycolor();
		
		/*context.registerShutdownHook();
		

		System.out.println("Application Started");
		Student student = context.getBean(Student.class);
		Student student2 = context.getBean(Student.class);
		student.show();
		System.out.println(System.identityHashCode(student));
		System.out.println(System.identityHashCode(student2)); // if we use singleton hashcode will be the same
		System.out.println("finish application");
		*/
		
	} 
	

}
