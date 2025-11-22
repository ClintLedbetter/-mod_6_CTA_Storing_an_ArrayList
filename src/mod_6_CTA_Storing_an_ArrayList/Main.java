package mod_6_CTA_Storing_an_ArrayList;

import java.util.ArrayList;

public class Main {

	public static void main(String[] args) {
		ArrayList<Student> students = new ArrayList<>();
		
		students.add(new Student(3, "Zack", "123 Main St"));
		students.add(new Student(1, "Robert", "456 Oak St"));
		students.add(new Student(2, "Charlie", "789 Pine St"));
		students.add(new Student(5, "David", "321 Maple St"));
		students.add(new Student(4, "Mark", "654 Cedar St"));
		students.add(new Student(6, "Frank", "987 Birch St"));
		students.add(new Student(8, "George", "147 Spruce St"));
		students.add(new Student(7, "Brett", "258 Willow St"));
		students.add(new Student(10, "Andrew", "369 Aspen St"));
		students.add(new Student(9, "Jack", "159 Fir St"));
		
		System.out.println("Before Sorting:");
		for (Student student : students) {
			System.out.println(student);
		}
		
		System.out.println("\nAfter Sorting by Name:");
		SelectionSorter.selectionSort(students, new StudentComparators.SortByName());
		for (Student student : students) {
			System.out.println(student);
		}
		
		System.out.println("\nAfter Sorting by Roll No:");
		SelectionSorter.selectionSort(students, new StudentComparators.SortByRollNo());
		for (Student student : students) {
			System.out.println(student);
		}
	}
}
