package code.java.basic.inputstream;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;

public class FileReaderDemo {

	public static void main(String[] args) {
		char[]data = new char[100];
 
		try {
			Reader reader = new FileReader("D:/test/data.txt");
			 System.out.println(reader.ready());// it will check our text have char or not if have it wil return true
			 reader.read(data);
			 System.out.println(data);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
