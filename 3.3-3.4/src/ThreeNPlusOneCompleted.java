
public class ThreeNPlusOneCompleted {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int number = getPosNumFromUser();
		// write the loop to execute 3N+1 here. Make sure to consider:
		// 1. Initialization
		int initialNumber = number;
		int count = 1;
		// 2. Continuation Condition
		while (number != 1) {
			// 3. Task each iteration
			System.out.print(number+" ");
			count++;
			// 4. Update 
			if (number%2 == 0) {
				number /= 2;
			} else {
				number = number * 3 + 1;
			}
		}
		// Remember to handle the last term if necessary
		System.out.println(number);

		
		System.out.println("ThreeNPlusOne: it took "+count+" terms to go from "+initialNumber+" to 1.");
	}

	public static int getPosNumFromUser() {
		int n;
		while (true) {
			System.out.print("Enter a positive number: ");
			n = TextIO.getlnInt();
			if (n > 0) { 
				break;
			}
			System.out.println("You must enter a number > 0!");
		}
		return n;
	}
}
