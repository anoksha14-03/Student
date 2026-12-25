import java.util.Scanner;
public class Student {
private int stid;
private String stname;
private double fees;
private double cgpa;
public void inputstudent() {
	Scanner sc= new Scanner(System.in);
	System.out.println("Enter id,name,fees,cgpa");
	this.stid=sc.nextInt();
	this.stname=sc.next();
	this.fees=sc.nextDouble();
	this.cgpa=sc.nextDouble();
	
	
}
public void showStudent() {
	System.out.println("Student id="+this.stid);
	System.out.println("Student name="+this.stname);
	System.out.println("Student fees="+this.fees);
	System.out.println("Student cgpa="+this.cgpa);
}
public void discount() {
	if(this.cgpa>=9.0)
	{
		System.out.println("Discount is 50%");
	}

	else if(this.cgpa>=8.0)
	{
		System.out.println("Discount is 25%");
	}

	else if(this.cgpa>=7.0)
	{
		System.out.println("Discount is 10%");
	}
	else
	{
		System.out.println("No Discount");
	}

}
}



