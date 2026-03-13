public class recursion3 {//print numbers with incrementing i-1
    static int i,n;
    static void f(int i,int n){
        if(i<1){
            return;
        }
        
        f(i-1,n);
        System.out.println(i);
    }
        
    public static void main(){
        int n1=10;
        f(n1,n1);
    }
    
}
