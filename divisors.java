import java.util.*;
class divisors {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        List<Integer> bhavi=new ArrayList<>();
        for(int i=1;i*i<n;i++){
            if(n%i==0 && i!=n/i){
            System.out.println(i);
            System.out.println(n/i);
            bhavi.add(i);
            bhavi.add(n/i);
            }
        }
        Collections.sort(bhavi);
        System.out.println(bhavi);
    
    }
}