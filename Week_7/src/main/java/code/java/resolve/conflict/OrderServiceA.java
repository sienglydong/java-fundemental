package code.java.resolve.conflict;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class OrderServiceA implements OrderService{

	@Override
	public String order() {
		return "Order From Service A";
	}

}
