import java.text.SimpleDateFormat;
import java.util.Date;
import java.text.ParseException;
public class DataFormat {

	
	public static void main(String[] args) {
		int num = 1234555;
		double deci = 2.71829;
		
		String formattedInteger = String.format("Formetted Integer: %,d", num);
		System.out.println(formattedInteger);
		
		String formattedDeci = String.format("Formatted pi: %.2f", deci);
		System.out.println(formattedDeci);
		
		try {
			SimpleDateFormat parser = new SimpleDateFormat("yyyy-mm-dd");
			Date fixedDate = parser.parse("2024-09-04");
			
			SimpleDateFormat sdf = new SimpleDateFormat("E, MMM dd yyyy");
			System.out.println("date: " + sdf.format(fixedDate));
		}catch(ParseException e) {
			System.out.println("Failed to parse the fixed date.");
		}
	}
}
