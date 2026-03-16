import java.util.*;//OPTIMAL APPROCAH TC=)O(m+n);SC=)O(1)//without new o/p array
public class unionOfArrays{
    public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int m=sc.nextInt();
    int n=sc.nextInt();
    int[] a1=new int[m];
    int[] a2=new int[n];
    System.out.println("First Array");
    for(int i=0;i<m;i++){
        a1[i]=sc.nextInt();
    }
    System.out.println("Second Array");
    for(int i=0;i<n;i++){
        a2[i]=sc.nextInt();
    }
    int[] union=new int[m+n];
    int i=0;
    int j=0;
    int k=0;
    while( i<m && j<n){
    if(a1[i]==a2[j]){
        if(k==0||union[k-1]!=a1[i]){
        union[k]=a1[i];
        k++;
        }
        i++;
        j++;
    }
    else if(a1[i]<a2[j]){
        if(k==0||union[k-1]!=a1[i]){
            union[k]=a1[i];
            k++;
        }
        i++;
    }
    else if(a2[j]<a1[i]){
        if(k==0||union[k-1]!=a2[j]){
        union[k]=a2[j];
        k++;
        }
        j++;
    }
    }
    while(i<m){
        if(union[k-1]!=a1[i]){
        union[k]=a1[i];
        k++;
        }
        i++;
    }
    while(j<n){
        if(union[k-1]!=a2[j]){
        union[k]=a2[j];
        k++;
        }
        j++;
    }
    for(int x=0;x<k;x++){
    System.out.println(union[x]);
    }
}
}

/*import java.util.*;//brute :TC=)O(n1logn+n2logn) because storing elemnts in sorted order
SC=)O(n1+n2)
public class intersectionOfArray {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        int a1[]={1,2,2,4,5};
        int a2[]={4,5,7,8,9};
        int m=a1.length;
        int n=a2.length;
        
        
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<m;i++){
            set.add(a1[i]);
        }
        for(int j=0;j<n;j++){
            set.add(a2[j]);
        }
            System.out.println(set);
            int[] arr=new int[set.size()];
            int i=0;
            for(int num:set){
                arr[i]=num;
                i++;
            }
            for(int k=0;k<set.size();k++){
                System.out.println(arr[k]);
            }
    }
} */
