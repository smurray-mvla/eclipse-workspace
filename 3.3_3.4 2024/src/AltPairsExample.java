
public class AltPairsExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	public String altPairs1(String str) {
		// Copy and paste the code between the comments into CodingBat->Warmup-2->altPairs
		String end = "";
		
		for (int n = 0; n < str.length(); n = n + 4) {
			
			
			
			end = end + str.charAt(n) + str.charAt(n+1);
			
			
			
		}
		return end;
		// copy to the line above...
	}
	
	public String altPairs2(String str) {
		// Copy and paste the code between the comments into CodingBat->Warmup-2->altPairs
		String myString = "";
		boolean addNextPair = true;
		
		for (int i = 0; i < str.length(); i += 2) {
			if (addNextPair) {
				if (i == str.length() - 1)
					myString += str.charAt(i);
				else
					myString += str.substring(i,i+2);
				addNextPair = false;
			}
		}
		return myString;
		// copy to the line above...
	}
}
