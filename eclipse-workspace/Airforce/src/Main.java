import java.util.Scanner;

public class Main{
	public static void main(String[] args) {
		Customer c=new Customer();
 		String cname,email;
 		long cno;
 		int age;
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the Name:");
		cname=s.nextLine();
		System.out.println("Enter the ContactNumber:");
		cno=Long.parseLong(s.nextLine());
		System.out.println("Enter the EmailId:");
		email=s.nextLine();
		System.out.println("Enter the Age:");
		age=Integer.parseInt(s.nextLine());
		c.setCustomerName(cname);
		c.setContactNumber(cno);
		c.setEmailId(email);
		c.setAge(age);
		System.out.println("Name:"+c.getCustomerName());
		System.out.println("ContactNumber:"+c.getContactNumber());
		System.out.println("EmailId:"+c.getEmailId());
		System.out.println("Age:"+c.getAge());
		
		
		

	}
}