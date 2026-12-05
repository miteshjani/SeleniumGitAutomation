package seleniumpractise;

public class PS2 extends PS3 {
	
	int a;
	
	public PS2(int a) {
		// TODO Auto-generated constructor stub
		super(a);
		this.a = a;
	}

	public int increment() {
		a =a +1;
		System.out.println("increment");
		System.out.println("increment1");
		System.out.println("increment2");
		System.out.println("increment3");
		System.out.println("increment4");
		return a;
	}
	
	public int increment1() {
		a =a +1;
		System.out.println("increment");
		System.out.println("increment1");
		System.out.println("increment2");
		System.out.println("increment3");
		System.out.println("increment4");
		return a;
	}
	public int decrement() {
		a =a - 1;
		System.out.println("decrement1");
		System.out.println("decrement2");
		System.out.println("decrement3");
		System.out.println("decrement4");
		return a;
	}

}
