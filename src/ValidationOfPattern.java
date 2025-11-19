
public class ValidationOfPattern {

	public static void main(String[] args) {
		String Pattern = "(?<=\\d)";
		
		try {
			"".matches(Pattern);
			System.out.println("The Pattern " + Pattern + " ' is valid.");
		}catch(Exception e) {
			System.out.println("The Pattern " + Pattern + "' is Not Valid");
		}
	}
	
}
