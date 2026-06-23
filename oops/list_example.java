import java.util.*;
public class list_example {
    public static void main(String[] args){
    List<String> li=new ArrayList<>();
    li.add("vaagdevi");
    
    li.add("college");
    li.add("of");
     for(String i: li)
   {
    System.out.println(i+" ");
   }
    
    li.set(0,"Jyostna");
    //System.out.print(li.contains("college"));

   for(String i: li)
   {
    System.out.println(i+" ");
   }
    }
    
}
