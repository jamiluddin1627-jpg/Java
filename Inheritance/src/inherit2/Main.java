package inherit2;

public class Main {

	public static void main(String[] args) {
		Exam ex = new Exam("LabExam");
		Department dept = new Department("2 hrs");
		CSEStudent cse = new CSEStudent("Java");
		cse.rollNo = "220238085";
		cse.sitForExam(ex,dept);
		Exam ex2 = new Exam("Theory");
		Department dept2 = new Department("3 hrs");
		BBAStudent bba = new BBAStudent("Accounting");
		bba.rollNo = "2201358085";
		bba.sitForExam(ex2, dept2);
	}

}
