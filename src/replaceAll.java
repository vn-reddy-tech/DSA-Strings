
public class replaceAll {

	public static void main(String[] args) {
		String word1 = "apple";
		String word2 = "bread";
		String word3 = "orange";
		
		String Transaction1 = word1.replaceAll("[aeiouAEIOU]","%");
		
		String Transaction2 = word2.replaceAll("[aeiouAEIOU]", "#");
		
		String Transaction3 = word3.toUpperCase();
		
		String result = Transaction1 + Transaction2 + Transaction3;
		
		System.out.println(result);
	}
	
}
