package arraylist;
import java.util.*;
public class ArrayListEx3 {

	public static void main(String[] args) {
	 
		Student s1 = new Student(101,"Jamil",22);
		Student s2 = new Student(102,"Tanjim",21);
		Student s3 = new Student(103," Tasnim",19);
        ArrayList <Student> list = new ArrayList<Student>();
        
        list.add(s1);
        list.add(s2);
        list.add(s3);
        
        Iterator<Student> it = list.iterator();
        while(it.hasNext()) {
        	Student st = (Student) it.next();
        	System.out.println(st.roll+" "+st.name+" "+st.age);
        }
	}

}
