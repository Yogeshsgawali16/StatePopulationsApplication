
public class NonStaticMembersDemo {
	int num;

	NonStaticMembersDemo() {
		System.out.println("Inside the constructor");
	}

	{
		System.out.println("Inside The non-static blocks");

	}

	public static void main(String args[]) {
		System.out.println("inside the main Methode");
		new NonStaticMembersDemo();
		new NonStaticMembersDemo();
		new NonStaticMembersDemo();
		new NonStaticMembersDemo();
	}
	static {
		System.out.println("Inside the static methode");
	}

}
