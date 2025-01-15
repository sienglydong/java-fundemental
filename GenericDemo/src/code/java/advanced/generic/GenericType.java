package code.java.advanced.generic;

public class GenericType<T> {
	private T value;
	

	public T getValue() {
		return value;
	}


	public void setValue(T value) {
		this.value = value;
	}


	public static void main(String[] args) {
		
		GenericType<String> type = new GenericType<>();
		type.setValue("Hello");
		String R = type.getValue();
		System.out.println(R);
		
	}

}
