public class Bitwise {
    // check number is even or odd

    // public static void evenodd(int num) {
    // int bitmask = 1;
    // if ((num & bitmask) == 0) {
    // System.out.println("even");

    // } else {
    // System.out.println("odd");
    // }
    // }

    // public static int getIthBit(int num ,int i) {
    // int bitmask = 1<<i;
    // if ((num & bitmask) == 0) {
    // return 0;

    // } else {
    // return 1;
    // }
    // }

    public static int setIthBit(int num, int i) {
        int bitmask = 1 << i;
        return num | bitmask;
    }

    public static int clearIthBit(int num, int i) {
        int bitmask = ~(1 << i);
        return num & bitmask;
    }

    public static int clearithbitinrange(int n, int i, int j) {
        int a = (-1) << (j + 1);
        int b = (1 << i) - 1;
        int bitmask = a | b;
        return n & bitmask;
    }

    // public static int updateIthBit(int n,int i,int newbit){
    // if (newbit==0){
    // return clearIthBit(n,i);

    // }else{
    // return setIthBit(n, i);
    // }
    // }

    // or
    // public static int updateIthBit(int n, int i, int newbit) {
    // n = clearIthBit(n, i);
    // int bitmask = newbit << i;
    // return n | bitmask;
    // }

    // public static int clearLastIthBIt(int n, int i) {
    // int bitmask = (-1)<<i;
    // return n & bitmask;
    // }

    // public static int fastexpr(int a, int n){
    // int ans=1;
    // while(n>0){
    // if((n&1)!=0){ //check lsb
    // ans=ans*a;

    // }
    // a=a*a;
    // n=n>>1;
    // }
    // return ans;
    // }

    // public static void checkPowOf2(int n){
    // if((n&(n-1))==0)){
    // System.out.println(" power of two");
    // }else{
    // System.out.println("not power of 2");
    // }
    // }

    // public static boolean checkPowOf2(int n){
    // return (n&(n-1))==0;
    // }

    public static int countsetbits(int n) {
        int count = 0;
        int bitmask = 1;
        while (n > 0) {

            if ((n & bitmask) == 1) {
                count++;
            }
            n = n >> 1;
        }
        return count;
    }

    public static void main(String[] args) {
        // evenodd(9);
        System.out.println(countsetbits(4));

    }
}