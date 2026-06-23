import java.util.*;
public class set_example {
    public static void main(String[] args){
        // List<Integer> li=Arrays.asList(10,20,30,19);
        // Set<Integer> ls=new HashSet<>();
        // ls.add(60);
        // ls.add(58);
        // ls.addAll(li);
        // System.out.println(ls);


        
        Map<Integer, String> mp=new HashMap<>();
        mp.put(1,"Jyostna");
        mp.put(2,"Rama");
        mp.put(3,"Karuna");

        for(Map.Entry<Integer, String> entry : mp.entrySet())
        {
            System.out.println(entry.getKey()+" -> "+entry.getValue());
        }

    }    
}
