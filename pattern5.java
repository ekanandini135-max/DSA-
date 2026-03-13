import java.util.*;
public class pattern5 {
    public static void main(String args[]){
        int num=1;
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for (int i=0;i<n;i++){
            for (int j=0;j<n;j++){
                System.out.print(num);
                num=num+1;
            }
            System.out.println();
        }
    }
}
