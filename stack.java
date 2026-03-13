public class stack {
    static int x,n,i;
    public static int f(int x,int n){
        if(n==0){
            return 1;
        }
        if(x==0) {
            return 0;
        }
        int c=x*f(x,n-1);
    return c;
    }
    public static void main(String[] args) {
        int x=4;
        int n=3;
        System.out.println(f(x,n));
    }
}
