import java.util.*;
class armstrong {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int temp=n;
        int sum=0;
        int count=0;
        while(temp>0){
            temp=temp/10;
            count=count+1;
        }
        temp=n;
        while(n>0){
            int c=n%10;
            sum+=Math.pow(c,count);
            n=n/10;
        }
        if(sum==temp){
        System.out.println("Armstrong");
    }
    else
    {
        System.out.println("Not ");
    }
    }
}