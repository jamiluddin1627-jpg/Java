package ans1;
public class FindLength {
	
	public int findLength(String s) {
        return s.length();
    }
    public static void main(String[] args) {
        String s = "BGC Trust University Bangladesh Approved By UGC";
        FindLength fl = new FindLength();
        int length = fl.findLength(s);
        System.out.println("Length of string: " + length);
    }

     }