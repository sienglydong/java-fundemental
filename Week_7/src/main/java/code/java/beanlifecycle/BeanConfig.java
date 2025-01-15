package code.java.beanlifecycle;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;

import code.java.resolve.conflict.ClassA;
import code.java.resolve.conflict.ClassB;
import code.java.resolve.conflict.Software;

@Configuration
//@ComponentScan(basePackages = {"code.java.beanlifecycle,code.java.resolve.conflict"})
//@ComponentScan(basePackages = {"code.java.beanlifecycle;code.java.resolve.conflict"})
//@ComponentScan("code.java.beanlifecycle")

/*
@ComponentScan(basePackageClasses = {Index.class,Software.class},
includeFilters = @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE ,classes = {ClassA.class , ClassB.class})
,excludeFilters = @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE ,classes = {Student.class}))

*/
@ComponentScan(basePackageClasses = {Index.class,Software.class})

public class BeanConfig {
/*
	@Bean(initMethod = "setup" , destroyMethod = "clear")
	public Student getStudent() {
		return new Student();
	}
	
	@Bean 
	public Subject subject() {
		return new Subject();
	}
	*/
	
	@Bean
	public String[] color() {
		return new String[] {"red","Blue","yellow"};	
		}
}
