import java.util.*;
class pattern1{
    public static void main(String args[])
    {
        Scanner c=new Scanner(System.in);
        int n=c.nextInt();
        pattern(n);

    }
    public static void pattern(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
           System.out.println(); 
        }
    }
}