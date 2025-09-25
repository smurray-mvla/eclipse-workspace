
public class RockPaperScissorsCompleted {
	// Constants never change. We use ALL CAPS to indicate constants
	// Since they never change, we can declare the variable as 'final'
	public static final int ROCK = 0;
	public static final int PAPER = 1;
	public static final int SCISSORS = 2;
	public static final int TIE = 0;
	public static final int COMP_WIN = 1;
	public static final int USER_WIN = 2;
	
	
	
	public static void main(String[] args) {
		System.out.println("Welcome to Rock, Paper, Scissors!");
		System.out.println("You will play against the computer.");
		playGame();
		System.out.println("Thanks for playing!");
	}
	
	/**
	 * Play the game:
	 * - query the user for how many round wins it takes to win the game
	 * - keep playing rounds until someone wins
	 *   - get the user move
	 *   - get the computer move
	 *   - determine the winner (or if there is a tie)
	 *   - output the result and current score
	 * - once the game is over, output the final result
	 */
	public static void playGame() {
		int firstToWin;
		int userScore = 0;
		int compScore = 0;
		do {
			System.out.print("\nWhat score do you want to play to? ");
			firstToWin = TextIO.getlnInt();
		} while (!isValidFirstToWin(firstToWin));
		
		while (userScore < firstToWin && compScore < firstToWin) {
			int userResponse = getUserResponse();
			int compResponse = getCompResponse();
			int result = determineWinner(userResponse,compResponse);
			if (result == USER_WIN) {
				userScore++;
				System.out.println("You win! Score is "+userScore+" to "+compScore);
			} else if (result == COMP_WIN) {
				compScore++;
				System.out.println("You lose! Score is "+userScore+" to "+compScore);				
			} else {
				System.out.println("TIE! Score is still "+userScore+" to "+compScore);				
			}				
		}
		if (userScore > compScore) {
			System.out.println("GAME OVER: You win!");
		} else {
			System.out.println("GAME OVER: Computer wins!");		
		}
		
	}
	
	/**
	 * Prompts the user to enter a move (rock, paper or scissors)
	 * - forces the user to be a valid response
	 * - uses a switch statement to convert the char to an int
	 * @return an integer indicating ROCK, PAPER or SCISSORS
	 */
	public static int getUserResponse() {
		char ch;
		do {
			System.out.print("Enter your move (r, p or s): ");
			ch = TextIO.getlnChar();
		} while (!isValidUserResponse(ch));
		switch (ch) {
		case 'r' : return ROCK;
		case 'p' : return PAPER;
		default :  return SCISSORS;
		}
	} 
	
	/**
	 * Generate the computer response (ROCK, PAPER, SCISSORS)
	 * @return an integer indicating ROCK, PAPER, SCISSORS
	 */
	public static int getCompResponse() {
		return ((int) (3* Math.random()));
	}
		
	/**
	 * Graphically display the responses and determine the winner
	 * @param userResponse
	 * @param compResponse
	 * @return an integer indicating if the computer won, the user won, or it was a tie
	 */
	public static int determineWinner(int userResponse, int compResponse) {
		String userVersusComp = ""+userResponse+compResponse;
		System.out.println(getVisualResult(userVersusComp));
		switch (userVersusComp) {
		case "12" :
		case "20" :
		case "01" : return COMP_WIN;
		case "21" :
		case "02" : 
		case "10" : return USER_WIN;
		default : return TIE;
		}
	}
	
	/**
	 * Gets a text-based visual representation of the user and computer responses
	 * @param userVersusComp
	 * @return the visual result as a String 
	 */
	public static String getVisualResult(String userVersusComp) {
		switch (userVersusComp) {
		case "00" : return "You         Comp\n\n __           __ \n/  \\         /  \\\n\\__/         \\__/";
		case "01" : return "You         Comp\n\n __            ___\n/  \\          /  /\n\\__/         /__/";
		case "02" : return "You         Comp\n\n __          O O\n/  \\          X\n\\__/         / \\";
		case "10" : return "You         Comp\n\n  ___          __ \n /  /         /  \\\n/__/          \\__/";
		case "11" : return "You         Comp\n\n  ___           ___\n /  /          /  /\n/__/          /__/";
		case "12" : return "You         Comp\n\n  ___         O O\n /  /          X\n/__/          / \\";
		case "20" : return "You         Comp\n\nO O          __ \n X          /  \\\n/ \\         \\__/";
		case "21" : return "You         Comp\n\nO O           ___\n X           /  /\n/ \\         /__/";
		default : return "You         Comp\n\nO O         O O\n X           X\n/ \\         / \\";
		}
	}
		
	/**
	 * determines if the user response is valid. If not, informs the user
	 * and reminds them what to enter
	 * 
	 * @param ch
	 * @return a boolean indicating whether or not the reponse was valid
	 */
	public static boolean isValidUserResponse(char ch) {
		if (ch == 'r' || ch == 'p' || ch == 's') { 
			return true;
		}
		System.out.println(ch+" is not a valid response. Please enter r, p, or s.");
		return false;
	}
		
	/**
	 * Checks that the number of rounds to determine a winner is a valid integer
	 * greater than 0; if not, prompts the user to enter a valid value.
	 * @param firstToWin
	 * @return true if the value is valid; false otherwise
	 */
	public static boolean isValidFirstToWin(int firstToWin) {
		if (firstToWin > 0) {
			return true;
		} 
		System.out.println("You must enter a postive integer\n");
		return (false);
	}
		
}

