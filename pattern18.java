import java.util.Scanner;

public class pattern18 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for (int i=0;i<2*n-1;i++){
            for (int j=0;j<2*n-1;j++){
                int top=i;
                int bot=2*n-2-i;
                int right=2*n-2-j;
                int left=j;
                int min=Math.min(Math.min(top,bot),Math.min(left,right));
                int value=n-min;
                System.out.print(value);
        }
            System.out.println();
        }
    }
}
