package practics;

class Student1 {
	int roll_no=1;
	String studentname="Pratik";
}
public class Student {


	public static void main(String[] args) {
		Student1 jay=new Student1();
		System.out.println(jay.roll_no);
		System.out.println(jay.studentname);
		
		System.out.println("***********************");
	
		Car BMW=new Car();
		System.out.println(BMW.price);
		System.out.println(BMW.name);
		System.out.println(BMW.color_name);

	}

}
class Car{
	int price=1000;
	String name="bmw";
	String color_name="Red";	
}
