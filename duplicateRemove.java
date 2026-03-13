import java.util.*;//brute force TC=O(n)
public class duplicateRemove {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[]={1,2,3,5,2,3,4};
        int n=arr.length;
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<n-1;i++){
            if(arr[i]!=arr[i+1]){
                set.add(arr[i]);
            }
        }
        System.out.println(set);
}
}
/*// Online Java Compiler
// Use this editor to write, compile and run your Java code online
OPTIMAL SOLUTION(two pointer approach),TC=O
class Main {
    public static void main(String[] args) {
        int arr[]={1,2,3,3,3,5};
        int n=arr.length;
        int i=0;
        for (int j=1;j<n;j++){
            if(arr[i]!=arr[j]){
                i++;
                arr[i]=arr[j];
            }
        }
        System.out.println("no of unique elements:"+(i+1));
        for(int k=0;k<n;k++){
            System.out.println(arr[k]);
        }
    }
} */