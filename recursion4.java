public class recursion4 {//print numbers with decrementing i-1
    static int i,n;
    static void f(int i,int n){
        if(i<1){
            return;
        }
        System.out.println(i);
        f(i-1,n);
    }
        
    public static void main(){
        int n1=10;
        f(n1,n1);
    }
    
}
