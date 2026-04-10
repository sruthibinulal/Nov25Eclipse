package collectionandmap.pkg;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class TreeMapPro {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeMap<Integer, String> ob = new TreeMap<Integer, String>();
		
		ob.put(102, "Ram");
		ob.put(100, "Kia");
		ob.put(101, "Thej");
		ob.put(114, "Ann");
		
		System.out.println(ob);
		
		Set mapset = ob.entrySet();
		Iterator itr = mapset.iterator();
		
		while(itr.hasNext()) {
			Map.Entry entry = (Map.Entry)itr.next();
			System.out.println(entry.getKey()+" : "+entry.getValue());

	}

}
}

	


