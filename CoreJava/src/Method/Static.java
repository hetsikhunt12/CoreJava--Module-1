package Method;

public class Static {
		static int count = 0;
		Static() {
	        count++;
	    }
	    static void showCount() {
	        System.out.println("Objects created: " + count);
	    }
	    public static void main(String[] args) {
	    	Static s1 = new Static();
	    	Static s2 = new Static();      
	        Static.showCount();
		}
}
