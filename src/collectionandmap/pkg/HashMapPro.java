package collectionandmap.pkg;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class HashMapPro {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HashMap<Integer,String> ob = new  HashMap<Integer, String>();
		
		ob.put(100, "Ram");
		ob.put(200, "Kia");
		ob.put(300, "Thej");
		ob.put(400, "Ann");
		
		System.out.println(ob);
		
		Set mapset = ob.entrySet();
		Iterator itr = mapset.iterator();
		
		while(itr.hasNext()) {
			Map.Entry entry = (Map.Entry)itr.next();
			System.out.println(entry.getKey()+" : "+entry.getValue());
		}
		

	}

}
