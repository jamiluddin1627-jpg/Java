package WarmUP1;

public class PosNeg {
	public boolean posNeg(int a, int b, boolean negative) {
		  if(negative){
		    if(a<0 && b<0){
		      return true;
		    }
		  }
		    else {
		      if((a<0 &&b>0)||(a>0&&b<0)){
		        return true;
		      }
		    }
		return false;
		}
	public static void main(String[] args) {
    PosNeg obj = new PosNeg();
    obj.posNeg(-2,-1,false);
    System.out.println(obj.posNeg(-2,1,false));
	}

}
