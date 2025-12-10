package Array_Type;
// Given an array of integers, return true if the array in length 1 as more, and the first and last element are equal.
// test array={1,2,3,1}_true
// test array={1,3,5,6}_false
public class ArrayCt { 
	int [] arr;
	public ArrayCt(int[] r){
		arr = r;
	}
	public boolean test() {
		if(arr.length>1&&arr[0]==arr[arr.length-1])
		return true;
		else {
			return false;
		}
	}
	
	public static void main(String[] args) {
        int[] array = {1,3,4,1};
        ArrayCt obj = new ArrayCt(array);
        obj.test();
        boolean result = obj.test();
        System.out.println(result);
    }
}