
public class AltPairsExampleCompleted {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("altPairs1(Hello) returns "+altPairs1("Hello"));
		System.out.println("altPairs1(Chocolate) returns "+altPairs1("Chocolate"));
		System.out.println("altPairs1(Hello) returns "+altPairs2("Hello"));
		System.out.println("altPairs2(Chocolate) returns "+altPairs2("Chocolate"));

	}

	public static String altPairs1(String str) {
		// Copy and paste the code between the comments into CodingBat->Warmup-2->altPairs
		String end = "";
		
		for (int n = 0; n < str.length(); n = n + 4) {
			
			//need to fix to avoid going out of bounds at n+1 
			//end = end + str.charAt(n) + str.charAt(n+1);
			end = end + str.charAt(n);   // conditional guarantees that this will work
			if (n+1 < str.length()) {    // check that there is a next character
				end += str.charAt(n+1);
			}	
			
		}
		return end;
		// copy to the line above...
	}
	
	public static String altPairs2(String str) {
		// Copy and paste the code between the comments into CodingBat->Warmup-2->altPairs
		String myString = "";
		boolean addNextPair = true;
		
		for (int i = 0; i < str.length(); i += 2) {
			if (addNextPair) {
				if (i == str.length() - 1)
					myString += str.charAt(i);
				else
					myString += str.substring(i,i+2);
				// Once this sets addNextPair to false, nothing sets it back to true
				//addNextPair = false;
			}
			// really want to toggle addNextPair each time through the loop
			// to get a true --> false --> true --> false.
			addNextPair = !addNextPair;
		}
		return myString;
		// copy to the line above...
	}
}
