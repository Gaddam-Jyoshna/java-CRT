import java.util.*;


public class hashmap {
    public static void main(String[] args){
        List<Integer>list=Arrays.asList(1,2,3,4,5,6,1,2,3,7,6,8,1,2,5,4,5,6);
        List<Integer>li=new ArrayList<>();
        Map<Integer, Integer> mp=new HashMap<>();

        li.addAll(list);
        //System.out.print(li);
       for(int val: li){
        mp.put(val, mp.getOrDefault(val, 0)+1);
       }
         System.out.println(mp);

     
    }    
    
}
