import java.util.*;

public class classroom {
    public static void main(String args[])
    {
        HashMap<String, Integer> hm = new HashMap<>();

        //insert
        hm.put("India",120);
        hm.put("Us",20);
        hm.put("Chinaa", 100);
        hm.put("Nepal", 5);
        
        //Iterate
        // Set<String> keys = hm.keySet();
        // System.out.println(keys);

        // for (String k : keys) {
        //     System.out.println("Key=" + k + ",value=" + hm.get(k));
        // }
        
        entrySet<String> keys = hm.entrySet();
        System.out.println(keys);

        for (String k : keys) {
            System.out.println("Key="+k+",value="+hm.get(k));
        }

        
        // System.out.println(hm);

        // //get
        // int population = hm.get("India");
        // System.out.println(population);

        // System.out.println(hm.get("Inda"));

        // //containskey
        // System.out.println(hm.containsKey("India"));
        // System.out.println(hm.containsKey("Indonesia"));

        // //remove
        // System.out.println(hm.remove("Us"));
        // System.out.println(hm.get("Us"));
        // System.out.println(hm);

        // //size
        // System.out.println(hm.size());

    }
}