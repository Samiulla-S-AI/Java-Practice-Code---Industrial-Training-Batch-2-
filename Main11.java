
class Main11{
    public static int dept(int a){
        if(a==1){
            return 1;
        }
        return a*dept(a-1);
    }
        public static void main(String[] args) {
       int a = dept(5);
       System.out.println(a);
    } 
}