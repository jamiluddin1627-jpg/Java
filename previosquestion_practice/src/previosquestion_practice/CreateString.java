package previosquestion_practice;

public class CreateString {
	 
	public String createString(String[] w) {
		StringBuilder sb = new StringBuilder();
		for(String word: w) {
			sb.append(word).append(" ");
		}
		return sb.toString();
	}
	public  int findLength(String s) {
		return s.length();
	}
  
	public static void main(String[] args) {
		String[] words = new String[] {"BGC", "TRUST", "UNIVERITY", "BANGLADESH", "Approved", "By", "UGC"};
		CreateString cs = new CreateString();
		String s = cs.createString( words);
		System.out.println(s);
		String m = "BGC TRUST UNIVERITY BANGLADESH Approved By UGC"; 

		int length = cs.findLength(m);
		System.out.println(length);
		
		String s1 = "is this good or is this bad";
		int index = s1.indexOf("BGC");
		System.out.println(index);
		
}
}