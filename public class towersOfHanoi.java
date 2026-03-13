public class towersOfHanoi {
    static int n;
    static String source,helper,destination;
    public static void towersOfHanoi(int n,String source,String helper,String destination){
        if(n==1){
            System.out.println("disk "+n+" moves from "+source+" to "+destination);
            return ;
        }
        towersOfHanoi(n-1,source,destination,helper);
        System.out.println("disk "+n+" from "+ source +" to "+destination);
        towersOfHanoi(n-1,helper,source,destination);
        
    }
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        towersOfHanoi(3,"A","B","C");
    }
}