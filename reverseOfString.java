class reverseOfString{
    static String str;
    static int index;
    public static void reverseString(String str,int index){
        if(index<0){
            return ;
        }
        System.out.print(str.charAt(index));
        reverseString(str,index-1);    
    }
    public static void main(String[] args) {
        String str="abcd";
        int n=str.length();
        reverseString(str,n-1);
    }
}
/* 
class Main {//return code
    static String str;
    static int index;
    public static String reverseString(String str,int index){
        String s="";
        if(index<0){
            return s;
        }
        else{
        s+=str.charAt(index);
        return s+reverseString(str,index-1);    
    }
    }
    public static void main(String[] args) {
        String str="abcd";
        int n=str.length();
        System.out.println(reverseString(str,n-1));
    }
}*/