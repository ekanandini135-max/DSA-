import java.util.*;
class prime{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int count=0;
        for(int i=1;i*i<n;i++){
            if(n%i==0 && i!=n/i){
            count+=2;
            
            }
        }
        if(count==2){
            System.out.println("Prime number");
        }
        else{
            System.out.println("Not a Prime number");
        }
    
    }
}