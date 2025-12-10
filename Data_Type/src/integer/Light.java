package integer;

public class Light {

	public static void main(String[] args) {
	int lightspeed;
	long days;
	long seconds;
	long distance;
	days = 1000;
	lightspeed = 18600;
	seconds =days*24*60*60;
	distance = lightspeed*seconds;
	System.out.println("In "+days+" days light will travel about "+ distance+" miles");

	}

}
