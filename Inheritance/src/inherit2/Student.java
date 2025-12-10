package inherit2;

public class Student {
	
	protected String rollNo;
	
	public Student() {
	}
		
		protected void sitForExam(Exam ex, Department dept) {
			System.out.print(ex.examType);
			System.out.println("Roll NO: "+rollNo);
			System.out.println("Duration is: "+dept.examDuration);
			
		}
	}

