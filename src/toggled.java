public class toggled {
    public static void main(String[] args) {
        
        String input = "Venkat Narendra Reddy";

        
        String result = toggleWords(input);

     
        System.out.println(result);
    }

    private static String toggleWords(String input) {
        String[] words = input.split(" ");
        StringBuilder toggled = new StringBuilder();

        for (String word : words) {
            StringBuilder toggledWord = new StringBuilder();
            for (int i = 0; i < word.length(); i++) {
                char ch = word.charAt(i);
              
                if (Character.isUpperCase(ch)) {
                    toggledWord.append(Character.toLowerCase(ch));
                } else {
                    toggledWord.append(Character.toUpperCase(ch));
                }
            }
            toggled.append(toggledWord).append(" ");
        }

        return toggled.toString().trim();
    }
}
