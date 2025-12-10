package collections;
import java.util.*;
public class ArrayListEx {

	public static void main(String[] args) {
		 
		ArrayList<Student> list = new ArrayList<Student>();
		
		Student s1 = new Student (85,"Jamil",22);
		Student s2 = new Student (46,"Amit",21);
		
		list.add(s1);
		list.add(s2);
		
		Iterator<Student> it = list.iterator();
		while(it.hasNext()) {
			Student st = it.next();
			System.out.println(st.roll+" "+st.name+" "+st.age);
		} 
      /* for(Student st: list) {
    	   System.out.println(st.roll+" "+st.name+" "+st.age);
       } */
	}

}
