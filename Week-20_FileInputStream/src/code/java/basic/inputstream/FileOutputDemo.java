package code.java.basic.inputstream;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class FileOutputDemo {

	public static void main(String[] args) {

		
		try {
			String text = "SiengSweetheart";
			OutputStream output = new FileOutputStream("D:/test/data2.txt",true);// keyword true it mean continues write
			output.write(text.getBytes());
			output.close();
			System.out.println("Finish");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
