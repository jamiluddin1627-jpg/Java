package inherit;

public class MaxEnddd {
	public int[] maxend(int[] nums) {
		int max = nums[0]>nums[2]?nums[0]:nums[2];
		nums[0]=max;
		nums[1]=max;
		nums[2]=max;
		return new int[] { nums[0],nums[1],nums[2]};
		}


	public static void main(String args[]) {
	
    int[] arr = {1,3,2};
	MaxEnddd obj = new MaxEnddd();
	obj.maxend(arr);
	//int[] result = obj.maxEnd3(arr);
    System.out.println(obj.maxend(arr));
	}

}
