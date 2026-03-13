public class factorial {
    static int n;
    static int f(int n){
        if(n==1){
            return 1;
        }
        return n*f((n-1));
    }
    public static void main(String[] args) {
        int n1=5;
        int c=f(n1);
        System.out.println(c);
    }
}
