public class alphabetpattern {
    public static void main(String[] args){
     for(int i=0;i<=5;i++)
     {
        for(int j=0;j<=i;j++){
            System.out.print((char)('A'+i)+" ");
        }
        System.out.println();
     }

     for(int i=0;i<5;i++)
     {
        for(int j=1;j<5-i;j++)
                {
                    System.out.print(" ");
                }
        for(int j=65;j<=65+i;j++)
        {
            System.out.print((char)(j)+" ");
        }
        for(int k=65+i-1;k>=65;k--){
            System.out.print((char)(k)+" ");
        }
        System.out.println();
     }
     int num1=65;
     for(int i=0;i<5;i++)
     {
        for(int j=0;j<=i;j++){
            System.out.print((char)(num1)+ " ");
            num1++;
        }
        System.out.println();
     }
}
}
