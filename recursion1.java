public class recursion1 {
    static int counts=0;
    static void f(){
        if(counts==1){
        return;
        }
        else{
            counts=counts+1;
            System.out.println(counts);
            f();
        }
    }
        
    public static void main(){
        f();
    }
    
}
