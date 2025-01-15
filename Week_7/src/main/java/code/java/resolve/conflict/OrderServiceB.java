package code.java.resolve.conflict;

import org.springframework.stereotype.Component;

@Component
public class OrderServiceB implements OrderService{

	@Override
	public String order() {
		return "Order From Service B";
	}

}
