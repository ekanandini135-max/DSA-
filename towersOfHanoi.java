public class towersOfHanoi {
static int n;
static String source,helper,destination;
    public static void towersOfHano(int n,String source,String helper,String destination){
        if(n==1){
            System.out.println("disk "+n+" moves from "+source+" to "+destination);
            return;
        }
        towersOfHano(n-1,source,destination,helper);
        System.out.println("disk "+n+" from "+ source +" to "+destination);
        towersOfHano(n-1,helper,source,destination);
        
    }
    public static void main(String[] args) {
        int n=3;
        towersOfHano(n,"A","B","C");
    }
}