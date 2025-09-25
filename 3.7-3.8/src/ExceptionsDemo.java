import java.io.*;

public class ExceptionsDemo {

	public static void main(String[] args) {
		runtimeExceptionDemo1();
			
		runtimeExceptionDemo2();

		compileTimeExceptionDemo();
		
	}
	
	// *** Runtime Exception #1 *** 
	// parseInt() throws a NumberFormatException if wrong format
	// Let's handle it gracefully with try...catch
	public static void runtimeExceptionDemo1() { 
		System.out.println("Trying to turn Strings \"3\" and \"pizza\" to ints");
		try {
			int num1 = Integer.parseInt("3"); 
			System.out.println("Num1 is: " + num1);
			int num2 = Integer.parseInt("pizza"); 
			System.out.println("Num2 is: " + num2);
		} catch (NumberFormatException e) {
			System.out.println("**Problem with input!!");
		}
	}
	
	// *** Runtime Exception #2 *** 
	// Let's handle the IndexOutOfBoundsException with try...catch 
	// (Notice that this problem is silly and contrived, 
	// normally you should just write your loops to not go out of bounds)
	public static void runtimeExceptionDemo2() {
		String name = "Quick brown fox"; // length is 15 (valid indices 0 - 14)
		
		// Handle the IndexOutOfBoundsException inside the while loop,
		// so that if it generates an invalid index, it prints "Out of Bounds!!" but then
		// keeps going with the loop instead of crashing
		int count = 100;
		while(count > 0) {
			// generate random int from 1 - 15 (15 would be out of bounds)
			int randIndex = (int)(Math.random()*name.length()) + 1;
			// charAt() throws an IndexOutOfBoundsException if illegal index
			try {
				System.out.print("index " + randIndex + ": ");
				System.out.println(name.charAt(randIndex));
			} catch (IndexOutOfBoundsException e) {
				System.out.println("Out of Bounds!!!");
			}
			count--;
		}
	}
	
	public static void compileTimeExceptionDemo() { // also known as a "Checked Exception" in Java
		// *** Compile Time (Checked) Exception #1 *** 
		// Checked Exceptions are checked at compile time
		// In other words, you can't even run the program until you specify how
		// you will handle certain potential problems


			try {
				FileReader reader = new FileReader("test.txt");
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	}
	
	
	
}
