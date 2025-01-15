package code.java.basic.inputstream;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

public class FileInputStreamDemo {

	public static void main(String[] args) {
		byte[] mydata = new byte[100];
		try {
			InputStream input = new FileInputStream("D:/test/data.txt");
			input.skip(12);//it mean skip 12 char then show char
			//System.out.println(input.available());// count char in the text
			//input.read(mydata);
			//System.out.println(Arrays.toString(mydata));
		//for(byte b : mydata) {
			
			//System.out.println((char)b);
			//}
			input.read(mydata, 12, 5);//it mean show 5char in the position 12
			
			
			String data = new String(mydata);
			System.out.println(data);
			
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
