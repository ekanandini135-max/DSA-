import java.util.*;

public class pattern14 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        char u='E';
        for(int i=0;i<n;i++){
            char num=(char)(u-i);
            for(;num<='E';num++){
                System.out.print(num);
            }
            System.out.println();
        }
        
    }
}

            