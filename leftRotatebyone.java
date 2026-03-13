//left roatate of array by 1 place
public class leftRotatebyone {//brute force
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        int n=arr.length;
        int temp=arr[0];
        for (int j=1;j<n;j++){
                arr[j-1]=arr[j];
            }
            arr[n-1]=temp;
        for(int k=0;k<n;k++){
            System.out.println(arr[k]);
        }
    }
}
/*
public class leftRotatebyone {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        int n=arr.length;
        int d=12;
        if(d>n){
            d=d%n;//d=n rotations give same array 
        }
        int[] temp=new int[d];
        for(int i=0;i<d;i++){
            temp[i]+=arr[i];
        }
        for(int j=d;j<n;j++){
            arr[j-d]=arr[j];
        }
        int i1=0;
        for(int j=(n-d);j<n;j++){
            arr[j]=temp[i1];//temp[j-(n-d)]
            i1++;
        }
        for(int k1=0;k1<n;k1++){
        System.out.println(arr[k1]);
        }
    }
    } */