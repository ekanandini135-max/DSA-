import java.util.*;//TC=O(n)
public class sLargest{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[]={7,8,8,8,8,8,8};
        int large=arr[0];
        int slarge=-1;
        int n=arr.length;
        for(int i=1;i<n;i++){
            if(arr[i]>large){
                slarge=large;
                large=arr[i];
            }
            else if(arr[i]<large&&arr[i]>slarge){
                slarge=arr[i];
            }
        }
        System.out.println(slarge);  
    }
}
/*import java.util.*;//better approach TC:O(2n)
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[]={7,8,8,8,8,8,8};
        int large=arr[0];
        int slarge=-1;
        int n=arr.length;
        for(int i=1;i<n;i++){
            if(arr[i]>large){
                large=arr[i];
            }
        }
            for(int i=0;i<n;i++){
            if(arr[i]<large){
                slarge=arr[i];
        }
        }
        System.out.println(slarge);
        
    }
} */

    /*import java.util.*;//brute force approach TC=O(nlogn+n)
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Try programiz.pro");
        int arr[]={7,8,8,9,8,8};
        int slarge=-1;
        int n=arr.length;
        Arrays.sort(arr);
        int large=arr[n-1];
            for(int i=0;i<n;i++){
            if(arr[i]<large){
                slarge=arr[i];
        }
        }
        System.out.println(slarge);
        
    }
} */