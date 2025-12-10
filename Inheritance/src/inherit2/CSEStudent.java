package inherit2;

public class CSEStudent extends Student {
	
	private String labSubject;
	
public CSEStudent(String labSubject) {
	this.labSubject = labSubject;
	System.out.println("Lab Exam for Subject: "+this.labSubject);
 }
}
