package Static;

public class browser {
  static {
	  search("www.wekipedia.com");
	  search2("ww.google.com");
	  
  }
	public static void search(String URL) {
		System.out.println( URL+"the wepage is oppend");
	}
	public static void search2(String URL) {
		System.out.println( URL+"the wepage is oppend");
	}
	
	
	public static void main(String[] args) {		
		System.out.println("Browser is Launched");

	}

}
