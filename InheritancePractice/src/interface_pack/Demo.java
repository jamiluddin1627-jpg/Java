package interface_pack;

import pack.Area;
import pack.Number;

public class Demo implements IStudentInfo, StudentDetails {
	public void showinfo() {
		System.out.println("Name: " + name);
		System.out.println("Age: " + age);
		System.out.println("Mobile No: " + mobno);
		System.out.println();
	}

	public void details() {
		System.out.println("Name: " + name1);
		System.out.println("Semester: " + semester);
		System.out.println("Section: " + section);
	}

	public static void main(String[] args) {
		Demo ob = new Demo();
		ob.showinfo();
		ob.details();
		Number superOb = new Number(10, 20);
		superOb.add();
		Area subOb = new Area(5, 6);
		subOb.area();
		subOb.add();

	}

}
