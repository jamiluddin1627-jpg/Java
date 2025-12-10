
public class Dance {
	
	int count;
	String name;
	
	public void display() {
		System.out.println(name+" was dancing "+count+" times with a shit guy.");
	}
	public void display1() {
		System.out.println("Vladimir Putin was dancing infront of Manjur Sir.");
	}
    
	public static void main(String[] args) {
	
     Dance obj = new Dance();
     Dance obj1 = new Dance();
     obj.display();
     obj1.display1();
	}

}
