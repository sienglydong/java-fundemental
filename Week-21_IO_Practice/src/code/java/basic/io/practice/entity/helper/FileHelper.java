package code.java.basic.io.practice.entity.helper;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileHelper {
	private static String fileName = "D:/Student_IO/students.txt";
	
	public static void saveTostring (String data) {
		
		File file = new File(fileName);
	
	try {
		FileWriter fileWriter = new FileWriter(file,true);
		BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
		bufferedWriter.write(data);
		bufferedWriter.newLine();
		bufferedWriter.close();
	} catch (IOException e) {
		e.printStackTrace();
	}
	
	}
public static List<String> readData(){
		
		File file = new File(fileName);
		List<String> datas = new ArrayList<>();
		 
		try {
			FileReader fileReader = new FileReader(file);
			BufferedReader bufferedReader = new BufferedReader(fileReader);
			String line = null;
			do {
				line =bufferedReader.readLine();
				if(line!=null) {
					datas.add(line);
				}
				//System.out.println(line);
			}while(line!=null);
			bufferedReader.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		return datas;
		
	}
}
