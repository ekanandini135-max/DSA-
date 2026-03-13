import java.util.*;
public class pattern13 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i-1;j++){
                System.out.print(" ");
            }
            char num='A';
            for(int j=0;j< 2*i+1;j++){
                System.out.print(num);
                if(j<(2*i+1)/2){
                num=(char)(num+1);
                }
                else{
                    num=(char)(num-1);
                }
            }
            for(int j=1;j>n-i-1;j++){
                System.out.print(" ");
            }
            System.out.println();
        }
        
    }
}
