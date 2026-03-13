import java.util.*;
class pattern3{
    public static void main(String args[])
    {
        Scanner c=new Scanner(System.in);
        int n=c.nextInt();
        pattern(n);

    }
    public static void pattern(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i;j++){
                System.out.print("*");
            }
        System.out.println(); 
        }
    }
}
