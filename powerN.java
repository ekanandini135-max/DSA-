public class powerN {
    public static int powerN1(int base, int n) {
    if(n==0){
    return 1;
    }
    return base*powerN1(base,n-1);
}
public static void main(String args[]){
    int base=10;
    int n=5;
    System.out.println(powerN1(base,n));
}
    
}
