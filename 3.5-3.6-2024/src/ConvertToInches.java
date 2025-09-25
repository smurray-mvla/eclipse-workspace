
public class ConvertToInches {
	
	double convertToInches() {
		
		String units;
		double measurement;
		double inches = 0.0;
		
		/* Read the users unit of measurement. */
		units = TextIO.getln().toLowerCase();
		
		/* Read user's measurement and convert to inches. */
		System.out.print("Enter the number of "+ units + ":  ");
		measurement = TextIO.getlnDouble();
		
		switch (units) {
		    case "inch":
		    case "inches":
		    case "in": inches = measurement;
		    case "foot":
		    case "feet":
		    case "ft": inches = measurement * 12;
		    case "yard":
		    case "yards":
		    case "yd": inches = measurement * 36;
		    case "mile":
		    case "miles":
		    case "mi": inches = measurement * 12 * 5280;
		}
		
		return inches;
	}
	

}
