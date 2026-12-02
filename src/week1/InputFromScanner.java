package week1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class InputFromScanner {

	public static void main(String[] args) {
		System.out.close();
		int myAge = getAge();
		int yourAge = getAge();
		System.out.println(myAge + " " + yourAge);
		
	}

	private static int getAge() {
		// TODO Auto-generated method stub
		Scanner in = new Scanner(System.in);
		System.out.println("Enter your age");
		int myAge = -1; // can only be used with initial assignment 
		while(myAge == -1) {
			try {
				myAge = in.nextInt();
				if (myAge < 0) {
					myAge = -1;
					throw new InputMismatchException();
				}
				
			}catch(InputMismatchException e) {
				System.err.println("Hey you need to type 0 or positive integer");
				System.out.println("Enter your age");
				in.nextLine();
			}		
		}
		//in.close(); 
		return myAge;
	}
}
