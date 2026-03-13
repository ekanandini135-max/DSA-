class extractsubstringcount {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        int c=0;
        String s="ekaekaerekakrk";
        int n=s.length();
        for(int i=0;i<n-1;i++){
            if (s.substring(i,i+2).equals("ka")){
                c=c+1;
            }
        }
        System.out.println(c);
    }
}