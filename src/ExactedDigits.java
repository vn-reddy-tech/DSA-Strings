
public class ExactedDigits {
	public static void main(String[] args) {
		String str = "abc123ABD567";
		String digit = "";
		
		for(int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			
			if(ch >= '0' && ch <= '9') {
				digit = digit + ch;
			}
		}
		
		System.out.println("ExactedDigits: " + digit);
	}
}
