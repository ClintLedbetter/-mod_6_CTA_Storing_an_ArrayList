package mod_6_CTA_Storing_an_ArrayList;

public class Student {
	int rollno;
	String name;
	String address;
	
	public Student(int rollno2, String name2, String address2) {
		this.rollno = rollno2;
		this.name = name2;
		this.address = address2;

	}

	@Override
	public String toString() {
		return "Student [rollno=" + rollno + ", name=" + name + ", address=" + address + "]";
	}

}
