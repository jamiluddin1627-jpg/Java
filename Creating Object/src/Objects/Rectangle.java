package Objects;

public class Rectangle {  
	
	int length;        
	int width;
	public void getdata(int x, int y) {
		length = x;
		width = y;
	}
	int Rearea() {
		int area = length*width;
		return(area);
	}
}
