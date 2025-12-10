package string;

public class equalsExample {
	
	public boolean equal() {
		String s1 = "Jamil";
		String s2 = "JamIL";
		 
		if(s1.equals(s2)) {
			return true;
		}
		return false;
	}

	public static void main(String[] args) {
		 
		equalsExample obj = new equalsExample();
		obj.equal();
		System.out.println(obj.equal());
	}

}
