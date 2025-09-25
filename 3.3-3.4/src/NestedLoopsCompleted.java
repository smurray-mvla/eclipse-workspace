
public class NestedLoopsCompleted {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		nestedPrint();
	}
	
	private static void nestedPrint() {
		int num1 = 0;
		int num2 = 0;
		while(num1 < 10) {
			while (num2 < 10) {
				System.out.print(""+num1 +num2+ " "); // need first "" so num1, num2 print are not added!
				num2++;
			}
			System.out.println();
			num2 = 0;
			num1++;
		}
	}	

}
