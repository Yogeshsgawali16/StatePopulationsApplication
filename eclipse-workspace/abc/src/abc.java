public class abc {
public static void main (String args[])
{
	System.out.println("hello");
}

static void show() {
	System.out.println("Methode cll");
	abc.show2();
}

static {
	System.out.println("static blocks");
}

static void show2() 
{
	System.out.println("Methode cll");
}
}

