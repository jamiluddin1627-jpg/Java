package inherit2;

public class BBAStudent extends Student {
	private String Subject;
	
	public BBAStudent(String Subject) {
		this.Subject = Subject;
		System.out.println("Exam for Subject: "+this.Subject);
	 }

}
