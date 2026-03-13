import java.util.*;
public class pattern16 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for (int i=1;i<=2*n-1;i++){
            int star=i;
            if(i>n){
                star=2*n-i;
            }
            for (int j=1;j<=star;j++){
                System.out.print("*");
            }
            int ins=0;
            if(i<n){
            ins=2*(n-i);  
            }
            else{
            ins=2*(i-n)  ;
            }
            for(int j=1;j<=ins;j++){
            System.out.print(" "); 
            }
            for (int j=1;j<=star;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
