
public class VowelsRemoving {
	
	public static void main(String[] args) {
		String input = "Amazing";
		StringBuilder result = new StringBuilder();
		for(char ch: input.toCharArray()) {
			if(!isvowel(ch)) {
				result.append(ch);
			}
		}
		System.out.println(result.toString());
	}

	private static boolean isvowel(char ch) {
	
		return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
				ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U';
	}

}
