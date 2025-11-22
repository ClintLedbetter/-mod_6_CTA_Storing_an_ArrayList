package mod_6_CTA_Storing_an_ArrayList;

import java.util.Comparator;

public class StudentComparators {

	public static class SortByName implements Comparator<Student> {
		@Override
		public int compare(Student s1, Student s2) {
			return s1.name.compareTo(s2.name);
		}
	}
	
	public static class SortByRollNo implements Comparator<Student> {
		@Override
		public int compare(Student s1, Student s2) {
			return Integer.compare(s1.rollno, s2.rollno);
		}
	}
}
