public class recursion2 {
    static int i,n;//incrementing using i+1
    static void f(int i,int n){
        if(i>n){
            return;
        }
        System.out.println(i);
        f(i+1,n);
    }
        
    public static void main(){
        int n1=10;
        f(1,n1);
    }
    
}
