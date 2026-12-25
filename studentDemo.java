public class StudentDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Student s1 = new Student();
        Student s2=new Student();
        System.out.println("enter s1 info");
        s1.inputstudent();
        System.out.println("enter s2 info");
        s2.inputstudent();
        System.out.println("s1 information");
        s1.showStudent();
        System.out.println("s2 information");
        s2.showStudent();
        System.out.println("s1 discount");
        s1.discount();
        System.out.println("s2 discount");
        s2.discount();
	}

}
