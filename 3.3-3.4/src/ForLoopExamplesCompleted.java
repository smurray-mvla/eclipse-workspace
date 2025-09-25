
public class ForLoopExamplesCompleted {

	public static void main(String[] args) {
		evens2To20_version1();
		evens2To20_version2();
		evens2To20_version3();
		iKnowMyABCs();
		System.out.println("stringSplosion(\"Code\") returns "+stringSplosion("Code"));
		System.out.println("stringSplosion(\"abc\") returns "+stringSplosion("abc"));
		System.out.println("stringSplosion(\"ab\") returns "+stringSplosion("ab"));

	}
	
	public static String stringSplosion(String str) {
		String myString = "";
		// recode stringSplosion using a for loop here (should only be 3 lines!)
		for (int i = 1; i <= str.length(); i++) {
			myString += str.substring(0,i);
		}
		return myString;
	}
	
	// count from 1 thru 10 by 1, multiply by 2!
	public static void evens2To20_version1() {
		System.out.println("Even numbers, 2 to 20 version 1:");
		for (int n = 1; n <= 10; n++) {
			System.out.println(2*n);
		}
	}
	
	//count from 2 to 20 by 2
	public static void evens2To20_version2() {
		System.out.println("Even numbers, 2 to 20 version 2:");
		for (int n = 2; n <= 20; n+=2) {
			System.out.println(n);
		}
	}

	// count from 2 to 20 by one, print even numbers only
	public static void evens2To20_version3() {
		System.out.println("Even numbers, 2 to 20 version 3:");
		for (int n = 2; n <= 20; n++) {
			if (n%2 == 0) {
				System.out.println(n);
			}
		}
	}

	// print the lower case alphabet from 'a' to 'z' in order
	// leverage the fact that ++ can be applied to chars in addition
	// to integers
	public static void iKnowMyABCs() {
		System.out.println("Lower case alphabet:");
		for (char ch = 'a'; ch <= 'z'; ch++ ) {
			System.out.print(ch);
		}
		System.out.println();
	}

}
