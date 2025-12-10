
public class DanceAgain {
		
		int id;
		String name;
		public DanceAgain(String n, int i) {
			 name = n;
			 id = i;
		}
		public void display() {
			System.out.println(name+" was dancing with Manjur Sir.");
			System.out.println("Aurpa saw this incident and told us confidently.");
			System.out.println(id+" "+name);
		}
	    
		public static void main(String[] args) {
		
	     DanceAgain obj = new DanceAgain("Fahim", 49);
	     DanceAgain obj1 = new DanceAgain("Rana", 84);
	     obj.display();
	     obj1.display();
		}
}
