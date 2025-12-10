package WarmUP1;

public class MissingChar {
	      public String missingChar(String str, int n) {
		  int len = str.length();
		  return str.substring(0,n).concat(str.substring(n+1,len));
		}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str1 = "Fahim";
        MissingChar obj = new MissingChar();
		obj.missingChar(str1,2);
		System.out.println(obj.missingChar(str1,2));
	}

}
