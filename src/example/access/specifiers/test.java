package example.access.specifiers;

import com.student.*;

public class test extends Student  {
	public static void main(String[] args) {
		//Student s1 = new Student ("Rohan","AIML",68,20,9.8f);
		test t1 = new test();
		System.out.println("The name of the University is "+ t1.department);
	}

}
