package week1;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;


public class InputFromFile {
	public static void main(String[] args) {
		String fileName = "Hello.txt";

		try {
			BufferedReader bf = new BufferedReader(new FileReader(fileName));
			String line = bf.readLine();
			while(line != null) {
				if (!line.isBlank()) {
					System.out.println(line.replaceAll(" ", ""));
				}
				line = bf.readLine();
			}
			bf.close();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.err.println("File cannot be found");
		} catch(IOException e) {
			e.printStackTrace();
			System.err.println("File cannot be read");
		}
		
		String str = new String("CS120");
		String str2  = new String ("CS120");
		System.out.println(str.equals(str2));
		
		str = str + "Students";
		
		StringBuilder strB= new StringBuilder("CS120");
		strB.append("Students");
		System.out.println(strB.toString());

		
		
		
	}

}
