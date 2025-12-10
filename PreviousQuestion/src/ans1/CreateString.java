package ans1;
public class CreateString {
	 public String createString(String[] w) {
	        StringBuilder sb = new StringBuilder();
	        for (String word : w) {
	            sb.append(word).append(" ");
	        }
	        return sb.toString();
	    }
    public static void main(String[] args) {
        String[] words = new String[]{"BGC", "Trust", "University", "Bangladesh", " ", "Approved", "By", "UGC"};
        CreateString cs = new CreateString();
        String createdString = cs.createString(words);
        System.out.println("Created string: " + createdString);
    }

    
}