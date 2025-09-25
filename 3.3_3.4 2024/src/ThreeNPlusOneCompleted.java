
public class ThreeNPlusOneCompleted {

	/**
	 * Implement the 3N+1 algorithm:
	 * Given a positive number (supplied by the user):
	 *   - print (not println) the number followed by ", "
	 *   - if the number is ODD, multiply number by 3 and add 1, increment count
	 *   - if the number is EVEN, divide number by 2, increment count
	 *   - repeat until number == 1;
	 */
	public static void main(String[] args) {
		int number = getPosNumFromUser();
		int initialNumber = number;
		int count = 1;
		while (number != 1) {
			System.out.print(number+", ");
			if (number % 2 == 0 ) {
				number /= 2;
			} else {
				number = 3 * number + 1;
			}
			count++;
		}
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
