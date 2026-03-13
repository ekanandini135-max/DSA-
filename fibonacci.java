public class fibonacci {
    static int a,b,n;
    public static void f(int a,int b,int n){
        if(n==0){
            return;
        }
    int c=a+b;
    System.out.println(c);
    f(b,c,n-1);
    }
    public static void main(String[] args) {
        int n1=7;
        int a1=0;
        int b1=1;
        System.out.println(a1);
        System.out.println(b1);
        f(a1,b1,n1-2);
    }
}
