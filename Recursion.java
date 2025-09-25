public class Recursion {

    // public static int fact(int n ){
    // if (n == 0 || n == 1) {
    // return 1; // base case
    // }
    // return n*fact(n-1);
    // }

    // public static void decrese(int n){

    // for(int i=n;i>=1;i--){

    // System.out.println(i);
    // }
    // }


    // public static void decrese(int n) {

    //     if (n == 0) {
    //         return;
    //     }
    //     System.out.println(n);
    //     decrese(n - 1);

    // }

    
    //     public static void increase(int n) {
         
    //     if (n==0) {
    //         return;
    //     }
    //     increase(n-1);
    //     System.out.println(n);
    

    // }

    //recursive approach
    public static int fact(int n ){
        if(n==0){
            return 1;
        }
       return  n*fact(n-1);
    }



     public static int sumofn(int n ){
        if(n==1){
            return 1;
        }
       return  n+fact(n-1);
    }


//normal approach
    //    public static int fact(int n ){
    //     int f=1;
    //     for(int i =1;i<=n;i++){
    //        f= f*i;
           
    //     }
    //     return f;
    // }

    public static void main(String[] args) {
        int n = 5;
        System.out.println(sumofn(2));
    //   fact(5);
    }
}
