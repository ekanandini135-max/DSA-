public class intersectionOfArray {//brute force TC=)O(n1*n2) SC=)O(n2)
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        int a1[]={1,2,2,4,5};
        int a2[]={1,2,2,3,4};
        int v[]={0,0,0,0,0};
        int[] arr=new int[a2.length];
        int k1=0;
        for (int i=0;i<a1.length;i++){
            for(int j=0;j<a2.length;j++){
                if(a1[i]==a2[j] && v[j]==0){
                    arr[i]=a1[i];
                    k1++;
                    break;
                }
                else if(a2[j]>a1[i] ){
                    break;
                }
            }
        }
        for(int k=0;k<k1;k++){
            System.out.println(arr[k]);
        }
    }
}
/*public class intersectionOfArray {//OPTIMAL TC=)O(m+n),SC=)O(1)
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        int a1[]={1,2,2,4,5};
        int a2[]={4,5,7,8,9};
        int m=a1.length;
        int n=a2.length;
        int[] arr=new int[a2.length];
        int i=0;
        int j=0;
        int k1=0;
        while(i<m && j<n){
            if(a1[i]==a2[j]){
                arr[k1]=a1[i];
                i++;
                j++;
                k1++;
            }
            else if(a1[i]>a2[j]){
                j++;
            }
            else if(a2[j]>a1[i]){
                i++;
            }
        }
        
        for(int k=0;k<k1;k++){
            System.out.println(arr[k]);
        }
    }
} */