package code.java.basic.innerclass;

public class Computer {
	
	private String model;
	
	public Computer (String model) {
		this.model =  model;
		
	}
	public void display() {
		System.out.println("From Outer Class");
	}
	private void Showinfo() {
		System.out.println("Computer Info");
	}
	
	static class Ram{
		private int memories ;
		public void show() {
			//cannot access the member variable of the outer class
		}
	}
	
	
	
	protected class Cpu {
		private int core;
		private String type;
		
		public Cpu(int core, String type) {
			super();
			this.core = core;
			this.type = type;
		}
		public void info() {
			System.out.println("Core:"+core);
			System.out.println("Type:"+type);
			display();
			Computer.this.Showinfo();
		}
		private void Showinfo() {
			System.out.println("CPU Info");
		}
		
	}

}
