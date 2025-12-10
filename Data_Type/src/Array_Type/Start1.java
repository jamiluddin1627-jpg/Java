package Array_Type;

public class Start1 {
	public int start1(int[] a, int[] b) {
		  int count = 0;
		  if(a.length>0&&a[0]==1)
		  count++;
		  if (b.length>0&&b[0]==1)
		  count++;
		  return count;
		}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      int[] c = {1,2};
      int[] d = {1,3};
      Start1 obj = new Start1();
      obj.start1(c,d);
      System.out.println(obj.start1(c,d));
	}

}
