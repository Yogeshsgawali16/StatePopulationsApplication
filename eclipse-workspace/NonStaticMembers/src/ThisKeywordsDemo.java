
public class ThisKeywordsDemo {

	int x;

	ThisKeywordsDemo() {
		System.out.println(this);
		System.out.println(this.x);

	}

	public static void main(String[] args) {
		new ThisKeywordsDemo();
		new ThisKeywordsDemo();
	}

}
