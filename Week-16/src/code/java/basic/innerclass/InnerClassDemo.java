package code.java.basic.innerclass;

import code.java.basic.innerclass.Computer.Ram;

public class InnerClassDemo {

	public static void main(String[] args) {

		
		Computer com1 = new Computer("Asus");
		com1.display();
		Computer.Cpu cpu = com1.new Cpu(4,"AMD");
		cpu.info();
		Computer.Ram ram1= new Ram();
	}

}
