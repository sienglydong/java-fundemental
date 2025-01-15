package code.jaava.advanced;

import java.lang.annotation.Annotation;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApplication {

	public static void main(String[] args) {
//		MarioGame marioGame = new MarioGame();
//		ZombieGame zombieGame = new ZombieGame();
//		
//
//		GameRunner gameRunner = new GameRunner(marioGame);
//		
//		gameRunner.moveDown();
//		gameRunner.moveUp();
		
		
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(Config.class);
		GameRunner gameRunner = context.getBean(GameRunner.class);
		gameRunner.moveUp();
		gameRunner.moveDown();
	}

}
