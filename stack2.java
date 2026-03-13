public class stack2 {
    static int x,n,i,p;
    public static int f(int x,int n){
        if(n==0){
            return 1;
        }
        if(x==0) {
            return 0;
        }
        if(n%2==0){
            p=f(x,n/2)*f(x,n/2);
        }
        else {
        p=f(x,n/2)*f(x,n/2)*x;
        }
    return p;
    }
    public static void main(String[] args) {
        int x=4;
        int n=3;
        System.out.println(f(x,n));
    }
}
