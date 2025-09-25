
public class DivisorCounter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int count = 1;
		int i = 0;
		String store = "";
		System.out.print("Enter a number: ");
		i = TextIO.getlnInt();
		while (count <= i) {
			if (i % count == 0) {
				store += count; 
				count++;
			}
			count++;
		
		}
		

	}

}
