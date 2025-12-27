package Static;
 class Driver{
	static {
		System.out.println("This is an static block");
	}
	{
		System.out.println("This is non static block");
		}
	static{
		System.out.println("This is static block2");
	}
}
public class Static {

	public static void main(String[] args) {
           
		System.out.println("Hello");
		Driver d1= new Driver();
		System.out.println("----------");
		System.out.println(d1);//---reference ID
		}

}
