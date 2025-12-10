package practice;

public class RefDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    BoxWeight weightbox = new BoxWeight(3, 5, 7, 8.37);
    Box plainbox = new Box();
    double vol;
    
    vol = weightbox.volume();
	 System.out.println("Volume of mybox1 is: "+vol);
	 System.out.println("Weight of mybox1 is: "+weightbox.weight);
	 System.out.println( );
	 
	 vol = plainbox.volume();
	 System.out.println("Volume of mybox1 is: "+vol);
	// System.out.println("Weight of mybox1 is: "+ plainbox.weight);
	 System.out.println( );
	}

}
