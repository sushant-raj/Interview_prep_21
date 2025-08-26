package collections;

import java.util.HashMap;
import java.util.Set;

public class MapDemo1 {
	public static void main(String[] args) {
		
		HashMap<Integer, String> hm = new HashMap<Integer, String>();
		hm.put(1, "Sushant");
		hm.put(2, "Rishu");
		hm.put(3,  "Moni");
		
		System.out.println("Values " + hm.values());
		System.out.println("KeySet " + hm.keySet());
		System.out.println("ContainsValue " + hm.containsValue("France"));
		System.out.println("get "+ hm.get(3));
		System.out.println(hm.remove(1));
		System.out.println(hm.values()); 
		
		Set s = hm.entrySet();
		for(Object o: s) {
			System.out.println(o);
		}
		
	}

}
