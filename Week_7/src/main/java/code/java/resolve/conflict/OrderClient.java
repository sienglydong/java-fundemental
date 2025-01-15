package code.java.resolve.conflict;

import javax.annotation.Resource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component

public class OrderClient {
	
	
	@Autowired
	//@Qualifier("orderServiceA")
	
	//@Resource(name = "orderServiceA")//resource come from autowired combined with qualifier
	
	private OrderService orderService;
	
	public void displayOrder() {
		System.out.println(orderService.order());
	}
	
}
