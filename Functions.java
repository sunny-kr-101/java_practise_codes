import java.util.Scanner;

public  class Functions {
    // public static int greet(){
//         for(int i = 1;i<=3;i++){
//             System.out.println("hello world");
//         }
// return 3;
//     }

//     public  static void add(int a ,int b){
//         int sum = a+b;
//         System.out.println(sum);

//     }


// public static void swap( int a,int b){
// int temp=a;
// a=b;
// b=temp;
// System.out.println(a);
// System.out.println(b);

// }

// public static long factorial(int n ){
//     long f=1;
//     for(int i=1;i<=n;i++){
//              f=f*i; 
             
//     }
//     // System.out.println(f);
//     return f;
// }

//binomial coefficient ncr
// public static long coffecient(int n ,int r){
     
//      long nfact= factorial(n);
//      long rfact= factorial(r);
//      long difference=factorial(n-r);
//     //  System.out.println(difference);
  
// // System.out.println(difffact);
//       long coeff= nfact/(rfact*difference);
//       return coeff;
     
// }


// public static boolean checkprime(int n){

//     boolean isprime=true;
//     if(n==1){
//         System.out.println("neither prime nor composite");
//     }else if( n==2){
//         System.out.println("prime");
//     }else{
//         for(int i = 2;i<=Math.sqrt(n);i++){
//            if (n%i==0){
//             isprime=false;
//            }
//         }
//          if(isprime==true){
//         System.out.println("prime");
//     }else{
//         System.out.println("composite");
//     }
//     }
   
// return isprime;
// }


//binary to decimal
 public static void btod(int n ){
    int number = n;
    int pow= 0;
    int decimal=0;
     

    while(n>0){
        int last= n%10;
        decimal=decimal+(last * (int)Math.pow(2, pow));
        pow++;
      n=n/10;


    }
          System.out.println("decimaal of "+number  +"is"+decimal);


 }


//decimal to binary

public static void dtob(int n) {
    int pow=0;
    int binarynum=0;
    while(n>0){
         int rem= n%2;
         binarynum= binarynum + (rem * (int)Math.pow(10,pow));
         pow++;
         n=n/2;

    }
    System.out.println(binarynum);
}






    public static void main(String[] args) {
    //  add(2,5);
// swap(1,2)




// factorial(15);
// System.out.println(coffecient(18, 2));
// checkprime(8);

// btod(101);
dtob(0 );








    }
} 