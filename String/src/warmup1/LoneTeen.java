package warmup1;

public class  LoneTeen {
    public boolean loneTeen(int a, int b){
    	if(((a>=13)&&(a<=19))&&((b>13)&&(b<=19))) {
    		return false;
    	}
    	if(((a>=13)&&(a<=19))||((b>13)&&(b<=19))) {
    		return true;
    	}
    	return false;
    }
    public static void main(String args[]) {
    	LoneTeen obj = new LoneTeen();
    	boolean result = obj.loneTeen(13, 19);
    	System.out.println(result);
    }
}
