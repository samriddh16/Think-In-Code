import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Hash0_Practice {
    public static void main(String[] args) {
        HashMap<Integer, String> hm = new HashMap<>();
        hm.put(307,"Samriddh");
        hm.put(296,"Neelay");
        hm.put(140,"Shalini");
        hm.put(306,"Saksham");

        System.out.println(hm);
        System.out.println(hm.get(307));
        System.out.println(hm.get(297));
        System.out.println(hm.containsKey(296));
        System.out.println(hm.containsKey(297));
        System.out.println(hm.containsValue("Adya"));
        System.out.println(hm.containsValue("Samriddh"));
        System.out.println(hm.remove(140));
        System.out.println(hm);
        System.out.println(hm.size());
        System.out.println(hm.isEmpty());
//        hm.clear();
//        System.out.println(hm);
//        System.out.println(hm.size());
//        System.out.println(hm.isEmpty());

        Set<Integer> set = hm.keySet();
        System.out.println(set);
        for(Integer key : set) {
            System.out.println("Key: " + key + " Value: " + hm.get(key));
        }
        Set<Map.Entry<Integer, String>> entry = hm.entrySet();
        System.out.println(entry);
        for (Map.Entry<Integer, String> e: entry) {
            System.out.println("Key: " + e.getKey() + " Value: " + e.getValue());
        }
    }
}
