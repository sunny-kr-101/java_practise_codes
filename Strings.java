import java.util.Scanner;

public class Strings {

    // public static void printletters(String str) {
    // for (int i = 0; i < str.length(); i++) {
    // System.out.println(str.charAt(i));

    // }
    // }

    // check if string is palindrome or not
    // public static boolean palindromesting(String str) {
    // Boolean ispalindrome=false;
    // for (int i = 0; i < str.length()/2; i++) {
    // if(str.charAt(i)==str.charAt(str.length()-1-i)){
    // ispalindrome=true;
    // }else{
    // ispalindrome=false;
    // }

    // }
    // if(ispalindrome==true){
    // System.out.println("palindrome");
    // }else{
    // System.out.println("it is not palindrome");
    // }
    // return false;
    // }

    ///get shortest path

    // public static float getpath(String path) {
    // int x = 0;
    // int y = 0;

    // for (int i = 0; i < path.length(); i++) {
    // char direction = path.charAt(i);
    // if (direction == 'N') {
    // y++;
    // } else if (direction == 'S') {
    // y--;
    // } else if (direction == 'E') {
    // x++;
    // } else {
    // x--;
    // }
    // }
    // int x2=x*x;
    // int y2= y*y;

    // return (float)Math.sqrt(x2+y2);
    // }

    // substring

    public static String printsubString(String str ,int si, int ei){
    String subString="";
    for(int i=si;i<ei;i++){
    subString+=str.charAt(i);
    }
    return subString;
    }

    // public static String toUpperCase(String str) {
    // StringBuilder sb = new StringBuilder("");

    // char ch = Character.toUpperCase(str.charAt(0));
    // sb.append(ch);
    // for (int i = 1; i < str.length(); i++) {
    // if (str.charAt(i) == ' ' && i<str.length()-1) {
    // sb.append(str.charAt(i));
    // i++;
    // sb.append(Character.toUpperCase(str.charAt(i)));
    // }else{
    // sb.append(str.charAt(i));
    // }
    // }
    // return sb.toString();

    // }

    // public static String stringcompression(String str) {

    // StringBuilder sb = new StringBuilder("");
    
    // for (int i = 0; i < str.length(); i++) {
    //     int count = 1;
    // while ( i < str.length() - 1 && str.charAt(i) == str.charAt(i + 1)) {
    // count++;
    // i++;

    // }
    // sb.append(str.charAt(i));
    // if (count > 1) {
    // sb.append(count);
    // }
    // }
    // return sb.toString();
    // }

    // public static String stringcompression(String str) {

    //     StringBuilder sb = new StringBuilder("");
    //     int count = 1;
    //     for (int i = 0; i < str.length(); i++) {

    //         if (i < str.length() - 1 && str.charAt(i) == str.charAt(i + 1)) {
    //             count++;

    //         } else {
    //             sb.append(str.charAt(i));
    //             if (count > 1) {
    //                 sb.append(count);
    //             }
    //             count = 1;
    //         }

    //     }
    //     return sb.toString();

    // }

    

    public static void main(String[] args) {

        // String name="sunny";
        // Scanner sc= new Scanner(System.in);
        // String name = sc.nextLine();
        // System.out.println( name);

        // System.out.println(name.length());

        // String fname = "racecar";
        // String lname = "kumar";
        // String fullname = fname + " " + lname;
        // System.out.println(fullname.charAt(0));
        // printletters(fname);
        // System.out.println(fname);
        // palindromesting(fname);

        // String path = "WNEENESENNN";
        // float res= getpath(path);
        // System.out.println("shortest distance is " +res);

        // String s1= "sunny";
        // String s2= "sunn";
        // String s3=new String(s1);

        // if(s1.equals(s3)){
        // System.out.println("equals");
        // }
        // else{System.out.println("not eqoals");}

        // String str= "sunny";
        // System.out.printlnintsubString(str, 0, 5));
        // System.out.println( str.substring(0,4));
        // String fruits[]= {"pple","mango","banana"};
        // String largest=fruits[0];

        // for(int i =0;i<fruits.length;i++){
        // if(largest.compareTo(fruits [i])<0){
        // largest=fruits[i];
        // }

        // }
        // System.out.println( largest);

        // StringBuilder sb = new StringBuilder("sunny");
        // if(sb.toString() instanceof String){
        // System.out.println("yes");
        // }

        // String str = "hi i am sunny";
        // System.out.println( toUpperCase(str));

        // string compression

        // String str = "aaaabbbcccccccdd";
        // System.out.println(stringcompression(str));

        // String str="suuuunaeiouny";
        // int count=0;

        // for(int i=0;i<str.length();i++){
        //     char ch= str.charAt(i);
        //     if(ch =='a'|| ch=='e'|| ch=='i'|| ch=='o'|| ch=='u'){
        //         count++;
        //     }
        // }
        // System.out.println(count);
        System.out.println(        printsubString("sunny", 2, 5));

    }
}
