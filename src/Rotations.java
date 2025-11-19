
public class Rotations {
	
	public static void main(String[] args) {
		String s1 = "abcde";
		String s2 = "deabc";
		
		if(isRotation(s1, s2)) {
			System.out.println("the String '" + s2 + "' is Rotational of '" + s1 + "'.");
		}else {
			System.out.println("The String '" + s2 + "' is Not Rotational of '" + s1 + "'.");
		}
	}
	
	public static boolean isRotation(String a, String b) {
		if(a.length() != b.length()) return false;
		return (a + a).contains(b);
	}

}
