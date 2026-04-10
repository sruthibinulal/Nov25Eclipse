package collectionandmap.pkg;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class LinkedHashMapPro {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedHashMap<Integer, String> ob = new LinkedHashMap<Integer, String>();
		
		ob.put(101, "Ram");
		ob.put(100, "Kia");
		ob.put(113, "Thej");
		ob.put(102, "Ann");
		
		System.out.println(ob);
		
		Set mapset = ob.entrySet();
		Iterator itr = mapset.iterator();
		
		while(itr.hasNext()) {
			Map.Entry entry = (Map.Entry)itr.next();
			System.out.println(entry.getKey()+" : "+entry.getValue());

	}

}
}
