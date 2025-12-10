package Array_Type;

public class Average {

	public static void main(String[] args) {
		double nums[]= {10.1,11.2,12.3,13.4,14.5};
		double result = 0;
		int x;
		for(x=0; x<5; x++) {
			result = result+nums[x];
		}
		System.out.println("Average: "+(result/5));
	}

}
