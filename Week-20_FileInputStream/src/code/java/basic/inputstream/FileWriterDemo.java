package code.java.basic.inputstream;

import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;

public class FileWriterDemo {

	public static void main(String[] args) {
		try {
			String text = "I love java programing haha";
			Writer writer = new FileWriter("D:/test/data2.txt",true);
			writer.write(text);
			//writer.flush();
			writer.close();
			System.out.println(text);
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
