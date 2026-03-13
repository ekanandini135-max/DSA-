// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.*;
class  sortedOrNot{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[]={1,2,3,5,5};
        int n=arr.length;
        boolean sorted=true;
       for( int i=0;i<n-1;i++){
           if(arr[i]>=arr[i+1]){
               sorted=false;
               break;
           }
       }
       if(sorted==true){
           System.out.println("True");
       }
       else{
           System.out.println("False");
       }
}
}