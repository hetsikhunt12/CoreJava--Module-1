package CollectionsFramework;
import java.util.HashMap;

public class HashMapDemo {
public static void main(String[] args) {
	HashMap m=new HashMap();
	m.put(101,"Hetsi");
	m.put(102,"Vraj");
	m.put(103,"Mahek");
	System.out.println("HashMap."+m);
	System.out.println("Value for key 2."+m.get(2));
	if(m.containsKey(4)) 
	{
		System.out.println("Key Exists.");
	}else 
	{
		System.out.println("Key Not Exists.");
	}
  }
}