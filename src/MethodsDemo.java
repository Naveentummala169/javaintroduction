
public class MethodsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// why methods
		
		MethodsDemo md = new MethodsDemo();
		String name = md.getData();
		System.out.println(name);
		
		MethodsDemo2 d1 = new MethodsDemo2();
		d1.getuserData();
		getData2();
	}
	public String getData()
	{
		System.out.println("Hello World");
		return "naveen java";
	}
	
	public static String getData2()
	{
		System.out.println("Hello World");
		return "naveen java";
	}
}

