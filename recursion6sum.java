/*public class recursion6 {parmater related sum
    static int n,sum;
    static int f(int n,int sum){
        if(n<1){
            return sum;
        }
        return f(n-1,sum+n);
    }
    public static void main(String args[]){
        int n1=3;
        System.out.println(f(n1,0));
    }
}/* */
public class recursion6sum {
    static int n;
    static int f(int n){
        if(n==1){
            return 1;
        }
        return (n+f(n-1));
    }
    public static void main(String[] args) {
        int n1=3;
        int c=f(n1);
        System.out.println(c);
    }
}
