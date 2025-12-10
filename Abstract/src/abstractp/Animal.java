package abstractp;

public abstract class Animal {
	
	public void animal() {
		System.out.println("Lion is  big cat.");
	}
	public abstract void all_bigcat();

}
class AllBigCat extends Animal{
	
public void all_bigcat() {
		 
	System.out.println("All Big cats are:Lion, Tiger, Black Panther, Leopard");
	}
 }
