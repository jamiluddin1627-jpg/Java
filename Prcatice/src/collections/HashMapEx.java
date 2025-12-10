package collections;
import java.util.*;
public class HashMapEx {

	public static void main(String[] args) {
		 HashMap<Integer,Student> map = new HashMap<>();
		 Student s1 = new Student(85,"Jamil",22);
		 Student s2 = new Student(89,"Abdur",21);
		 map.put(1, s1);
		 map.put(2, s2);
		 
		 for(Map.Entry<Integer,Student> m: map.entrySet()) {
			 int key = m.getKey();
			 Student st = m.getValue();
			 System.out.println(key+" Details: ");
			 System.out.println(st.roll+" "+st.name+" "+st.age);
			 System.out.println( );
		 }

	}

}
