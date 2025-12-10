package WarmUP1;

public class FrontTimes {
	public String frontTimes(String str, int n) {
		  int len = str.length();
		 String temp = "";
		 if(len>4){
		 for(int i=0; i<n ; i++){
		   temp+=str.substring(0,3);
		 }
		 }
		 else
		 for(int j = 0; j<n; j++)
		 {
		   temp+=str;
		} 
		return temp;
		}

	public static void main(String[] args) {
	  //String str1= "Abc";// TODO Auto-generated method stub
      FrontTimes obj = new FrontTimes();
      obj.frontTimes("Abc",3);
      System.out.println(obj.frontTimes("Abc",3));
	}

}
