package question;

import java.util.HashMap;

class Student {
	int rollNo;
	String name;
	String semester;
	String section;
	String email;
	String mobile;
	HashMap<Integer, Student> students = new HashMap<Integer, Student>();

	public void printStudentInfo(Student  s) {
		System.out.println("Roll No: " +  s.rollNo);
		System.out.println("Name: " +  s.name);
		System.out.println("Semester: " +  s.semester);
		System.out.println("Section: " +  s.section);
		System.out.println("Email: " +  s.email);
		System.out.println("Mobile: " +  s.mobile);
	}

	public void storeStudent(Student  s) {
		students.put( s.rollNo,  s);
	}

	public void retrieveStudent(int rollNo) {
	    students.get(rollNo);
	}

	public static void main(String[] args) {
		Student student1 = new Student();
		student1.rollNo = 1;
		student1.name = "Alice";
		student1.semester = "Fall";
		student1.section = "A";
		student1.email = "alice@example.com";
		student1.mobile = "1234567890";
 
		Student students = new Student();
		students.storeStudent(student1);
		students.retrieveStudent(1);
		students.printStudentInfo(student1);
	}
}