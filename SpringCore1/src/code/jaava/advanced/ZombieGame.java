package code.jaava.advanced;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class ZombieGame implements Game{

	@Override
	public void up() {
		System.out.println("Go forward");
	}

	@Override
	public void down() {
		System.out.println("Go Back");		
	}

	@Override
	public void left() {
		System.out.println("Go left");
	}

	@Override
	public void right() {
		System.out.println("Go right");
	}

}
