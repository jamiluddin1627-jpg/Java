package treeset;
import java.util.*;
public class TreesetExample {

	public static void main(String args[]) {
		 
		TreeSet<Student>  set = new TreeSet<Student>();
		
		Student s1 = new Student ("jhhu","Jamil");
		Student s2 = new Student ("jhh","Amit");
		
		 set.add(s1);
		 set.add(s2);
		
		Iterator<Student> it = set.iterator();
		while(it.hasNext()) {
			Student st =(Student) it.next();
			System.out.println(st.RollNo+" "+st.name+" "+st.name);
		} 
	}


}
