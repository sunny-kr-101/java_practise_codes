public class Patterns {

    //hollow rectangle
    public static void hollow_rectangle(int totRows, int totCols) {
        for (int i = 1; i <= totRows; i++) {
            for (int j = 1; j <= totCols; j++) {
                if (i == 1 || i == totRows || j == 1 || j == totCols||i==j || i==j||i+j==totCols) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }


//hollow triangle


    //    public static void hollow_triangle(int totRows, int totCols) {
    //     for (int i = 1; i <= totRows; i++) {
    //         for (int j = 1; j <= totCols; j++) {
    //             if (j==1||i==totRows||i==j) {
    //                 System.out.print("*");
    //             } else {
    //                 System.out.print(" ");
    //             }
    //         }
    //         System.out.println();
    //     }
    // }




    /*
        *
       **
      ***
     **** 
     */
// public static void half_pyramid(int n){
//     for(int i =1;i<=n;i++){
//         for(int j =1;j<=n-i;j++){
//             System.out.print(" ");
//         }
//         for(int j=1;j<=i;j++){
//             System.out.print("*");
//         }
//         System.out.println();
//     }
//     }

/*
 ****
  ***
   **
    *
 */

// public static void inverted_half_pyramid(int n){
//     for(int i =1;i<=n;i++){
//         for(int j=1;j<=i-1;j++){
//             System.out.print(" ");
//         }
//         for(int j=1;j<=(n-i+1);j++){
//             System.out.print("*");
//         }
//         System.out.println();
//     }
//     }

/*
 * 12345
 * 1234
 * 123
 * 12
 * 1
 */

//     public static void number_half_pyramid(int n){
//      for (int i = 1; i<=n;i++){
//         for(int j = 1;j<=(n-i+1);j++){
//             System.out.print(j);
//         }
//         System.err.println();
//      }
//     }

/*
 * 1
 * 23
 * 456
 * 78910
 */


//     public static void floid_triangle(int n  ){
//         int num = 1;

//         for(int i=1;i<=n;i++){
//             for(int j = 1;j<=i;j++){
//                 System.out.print(num);
//                 num++;
//             }
//             System.err.println();
//         }
//     }




// not so much accurate
    // public static void _01triangle(int n  ){
    //     boolean num = true;

    //     for(int i=1;i<=n;i++){
    //         for(int j = 1;j<=i;j++){
    //             System.out.print(num?1:0);
    //             num=!num;
    //         }
    //         System.err.println();
    //     }
    // }

//more accurrate
 /*1
 * 01
 * 101
 * 0101
 * 10101
 */
    //   public static void _01triangle(int n  ){
    //     for(int i=1;i<=n;i++){

    //         for(int j = 1;j<=i;j++){
                
            
    //         if((i+j)%2==0){
    //            System.out.print("1");
    //         }else{
    //            System.out.print("0");
    //         }
    //     }
    //         System.err.println();
    //     }
    // }


     public static void solidRhombus(int n){
    for(int i =1;i<=n;i++){
        for(int j =1;j<=n-i;j++){
            System.out.print(" ");
        }
        for(int j=1;j<n;j++){
            System.out.print("*");
        }
        System.out.println();
    }
    }


    public static void main(String[] args) {

        hollow_rectangle(10, 10);
        // hollow_triangle(10, 10);
// half_pyramid(4);
// inverted_half_pyramid(4);
 
//  number_half_pyramid(5);
//  floid_triangle(5);
// _01triangle(5);
// solidRhombus(10);



        // int a = 5;
        // int b = 2;
        // int c = 3;

        // if((a>=b)&&(a>=c)){
        // System.out.println("a is greater");

        // }else if(b>=c ){
        // System.out.println("b is greater");
        // }else{
        // System.out.println("c is greater");
        // }

        // int num = 10;
        // String typpe = ((num%2)==0)?"even":"odd";
        // System.out.println(typpe);

        // int i = 1;
        // do{
        // System.out.println("hello");
        // i++;
        // }while(i<=10);

        // loops
        // Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();
        // int sum =0;
        // int i=1;
        // while(i<=n){
        // sum +=i;
        // i++;

        // }
        // System.out.println(i);
        // System.out.println("sum is"+sum);

        // for( int line=1; line>=4; line++){
        // System.out.println("****");
        // }

        // int num = 10;

        // // int rev=0;

        // while(num>0){
        // int last= num%10;
        // System.out.print(last);
        // // rev =(rev*10)+last;

        // num=num/10;

        // }

        // System.out.println(rev);

        // Scanner sc = new Scanner(System.in);
        // System.out.println("enter n");
        // int n = sc.nextInt();

        // while (n>0) {
        // int last = n%10;
        // System.out.print(last);
        // n=n/10;

        // }

        // int n = 123; //using for loop
        // for(;n>0;n=n/10){
        // int last = n%10;
        // System.out.print(last);
        // }

        // Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();
        // boolean isprime = true;

        // if (n ==2){
        // System.out.println("n is prime");
        // }else{

        // for(int i =2;i<=n-1;i++){
        // if(n%i==0){
        // isprime=false;

        // }
        // }
        // if(isprime== true){
        // System.out.println("n is prime");
        // }else{
        // System.out.println("n is not prime");
        // }
        // }

        // more optimized loop only runs for underroot n times

        // Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();
        // boolean isprime = true;
        // if (n==1){
        // System.out.println("num is neither prime nor composite");
        // }
        // else if (n ==2){
        // System.out.println("n is prime");
        // }else{

        // for(int i =2;i<=Math.sqrt(n);i++){
        // if(n%i==0){
        // isprime=false;
        // break;

        // }
        // }
        // if(isprime== true){
        // System.out.println("n is prime");
        // }else{
        // System.out.println("n is not prime");
        // }
        // }

        // do{
        // System.out.println("enter your number");
        // int num = sc.nextInt();
        // if(num%10==0){
        // break;
        // }
        // System.out.println(num);
        // }while(true);

        // while(true){
        // System.out.println("enter num1");
        // int num = sc.nextInt();
        // if (num%10 ==0) {
        // break;

        // }
        // System.out.println(num);
        // }

        // nested loop

        // *
        // **
        // ***
        // ****
        // for(int i =1;i<=4;i++){
        // for(int j=1;j>=i;j++){
        // System.out.print("*");
        // }
        // System.out.println();
        // }

        // ****
        // ***
        // **
        // *
        // for( int i=1;i<=5;i++){
        // for(int j=5;j>=i;j--){ // for(intj=1;j<=(n-i+1);j++)
        // System.out.print("*");
        // }
        // System.out.println();

        // }

        // more optimised
        // int n = 4;
        // for(int i = 1;i<=n;i++){
        // for(int j =1;j<=(n-i+1);j++){
        // System.out.print("*");
        // }
        // System.out.println();
        // }

        // int n =10;
        // for(int i = 1;i<=n;i++){
        // for( int j=1;j<=i;j++){
        // System.out.print(j);
        // }
        // System.out.println();
        // }

        // for(int i = 1;i<=n;i++){
        // for(int j =1;j<=(n-i+1);j++){
        // System.out.print(j);

        // }
        // System.out.println();
        // }

        // A
        // BC
        // DEF
        // GHIJ

        // int n=4;
        // char ch = 'A';
        // for(int line = 1;line<=n;line++){
        // for( int chars=1;chars<=line;chars++){
        // System.out.print(ch);
        // ch++;
        // }
        // System.out.println();
        // }

        // int n=4;
        // int counter = 1;
        // for(int line = 1;line<=n;line++){
        // for( int chars=1;chars<=line;chars++){
        // System.out.print(counter);
        // counter++;
        // }
        // System.out.println();
        // }
        // int n =5;
        // for(int i =1;i<=10;i++){
        // System.out.println("5"+"*"+i+"="+n*i );
        // }

        // for(int i = 1;i<=10;i++){
        // System.out.println("table of "+i);

        // for(int j= 1;j<=10;j++){
        // System.out.println(i+"*"+j+"="+i*j);
        // }
        // }

        // int n =4;
        // int num=1;

        // for(int i = 1;i<=n;i++){
        // for(int j =1;j<=i;j++){
        // System.out.print(num);
        // num++;
        // }
        // System.out.println();
        // }

    }
}
