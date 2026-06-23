import java.util.Arrays;
import java.util.Scanner;
public class Aboutstrings {
    // public static void palindrome(String s){
    // char[] ans=s.toCharArray();
    // int low=0;
    // int high=s.length()-1;
    // boolean flag=false;
    // while(low<=high){
    //     if(ans[low]==ans[high])
    //     {
    //         flag=true;
    //     }
    //     else{
    //         flag=false;
    //         break;
            
    //     }
    //     low++;
    //     high--;
    // }
    // if(flag==true)
    // {
    //       System.out.println("Yes this string is a palindrome");
    // }
    // else{
    //      System.out.println("No, It is not a palindrome");
    // }
    // }
    public static void countingvowels(String s){
        char[] ans=s.toCharArray();
        int count_vowel=0;
        int count_const=0;
        for(int i=0;i<ans.length;i++){
        if(Character.isLetterOrDigit(ans[i])){
        if(ans[i]=='a'||ans[i]=='e'||ans[i]=='i'||ans[i]=='o'||ans[i]=='u'||ans[i]=='A'||ans[i]=='E'||ans[i]=='I'||ans[i]=='O'||ans[i]=='U'){
            count_vowel++;
        }
        else{
            count_const++;
        }
    }
}
        System.out.println("Count of Vowels "+ count_vowel);
        System.out.println("Count of consonants "+ count_const);


    }

    public static void main(String[] args)
{
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter String");
    String s1=sc.nextLine();                          // for this type the data is stored in the string pool
    //String s2=new String("Jyoshna");     //this type of memory allocation is in the heap memory


    //1.Built-in functions
    // System.out.println(s1.ansarAt(4));
    // System.out.println(s1.toUpperCase());
    // System.out.println(s1.toLowerCase());
    // System.out.println(s1.length());              //in array length is a way to find length in Strings it is a function
    // System.out.println(s1.substring(0,5));
    // System.out.println(s1.contains("jy"));
    // System.out.println(s1.indexOf('y'));
    char[] ans=s1.toCharArray();
     System.out.println(Arrays.toString(s1.split(" ")));



    //creating a ansaracter array and reverse of a string
    // char[] ans=s1.toCharArray();

    // int low=0;
    // int high=s1.length()-1;
    // while(low<high){
    //     char  temp=ans[low];
    //     ans[low]=ans[high];
    //     ans[high]=temp;
    //     low++;
    //     high--;
    // }
    // System.out.print(ans);

    //palindrome(s1);
    //countingvowels(s1);

}
    
}
