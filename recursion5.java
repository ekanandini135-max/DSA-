public class recursion5{//print numbers with decrementing i+1
    static int i,n;
    static void f(int i,int n){
        if(i>n){
            return;
        }
        
        f(i+1,n);
        System.out.println(i);
    }
        
    public static void main(){
        int n1=10;
        f(1,n1);
    }
    
}
