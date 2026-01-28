package hasMap;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class hasMapIntrView {

    public static void hashMapCoding(String s) {
        Map<Character,Long> res = new HashMap<>();

        res.put('a', 1L);
        res.put('b', 2L);

        for (Map.Entry<Character, Long> e : res.entrySet()) {
            res.put('c', 3L);
        }

        Map<Character, Long> map = new ConcurrentHashMap<>();
        // how to escape concurrent Modification Error , through concurrentHashMap && Iterator

        for (Map.Entry<Character, Long> e : map.entrySet()) {
            map.put('x', 10L); // ✅ allowed
        }
        Iterator<Map.Entry<Character, Long>> itr = map.entrySet().iterator();

        while (itr.hasNext()) {
            Map.Entry<Character, Long> e = itr.next();
            if (e.getValue() == 0) {
                itr.remove(); // ✅ safe
            }
        }



        Set<Map.Entry<Character,Long>> mp =  res.entrySet();
        for(Map.Entry<Character,Long> eachEntry : mp){
            eachEntry.getValue();
            eachEntry.getKey();
        }


        while(itr.hasNext()){
            itr.next();
        }

    }
}
