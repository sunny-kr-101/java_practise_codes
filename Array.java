import java.util.Scanner;

public class Array {

    // public static void update(int marks[]){
    // for(int i=0;i<marks.length;i++){
    // marks[i]+=1;
    // System.out.println(marks[i]);
    // }
    // }
// 
    // public static int linearSearch(int arr[], int target) {

    //     for (int i = 0; i < arr.length; i++) {
    //         if (arr[i] == target) {
    //             return i;
    //         }
    //     }
    //     return -1;
    // }
    // public static int linearSearch(String menu[], String key) {

    // for (int i = 0; i < menu.length; i++) {
    // if (menu[i] == key) {
    // return i;
    // }
    // }
    // return -1;
    // }

    // largest number in an array
    // public static int largestNum(int arr[] ) {
    // int max= Integer.MIN_VALUE; // -infinity
    // int min= Integer.MAX_VALUE; // infinity
    // for (int i = 0; i < arr.length; i++) {

    // if (arr[i] > max) {
    // max = arr[i];
    // }
    // if(arr[i]<min){
    // min=arr[i];
    // }
    // }
    // System.out.println("smallest value is :" + min);
    // return max;
    // }

    // binary search
    // public static int binarySearch(int arr[], int key) {
    // int start = 0;
    // int end = arr.length - 1;
    // while (start <= end) {
    // int mid = (start + end) / 2;
    // if (arr[mid] == key) { //found
    // return mid;
    // }
    // if (arr[mid] < key) { //right
    // start = mid + 1;
    // } else { //left
    // end = mid - 1;
    // }
    // }
    // return -1;
    // }
    // public static void reversedArr(int arr[]){
    // int start =0;
    // int end = arr.length-1;

    // while(start<end){
    // int temp = arr[end];
    // arr[end]=arr[start];
    // arr[start]=temp;
    // start++;
    // end--;
    // }
    // }

    // public static void pairedArr( int arr[]){
    // for(int i=0;i<arr.length;i++){
    // for(int j=i+1;j<arr.length;j++){
    // System.out.println( "( "+arr[i]+","+ arr[j] +")");
    // }
    // }
    // }

    // public static void subArrays(int arr[]) {
    // int ts = 0;

    // for (int i = 0; i < arr.length; i++) {
    // for (int j = i; j < arr.length; j++) {

    // for (int k = i; k <= j; k++) {

    // System.out.print(arr[k] + " ");
    // ts++;

    // }
    // System.out.println(" ");
    // }

    // }
    // System.out.println(ts);
    // }

    // public static void subArraysWithSum(int arr[]) {
    // int ts = 0;

    // for (int i = 0; i < arr.length; i++) {
    // for (int j = i; j < arr.length; j++) {
    // int sum = 0;
    // for (int k = i; k <= j; k++) {

    // System.out.print(arr[k] + " ");

    // sum += arr[k];

    // }
    // System.out.println("sum is " + sum);
    // ts++;
    // }

    // }
    // System.out.println("no of subarray is:" + ts);
    // }

    // public static void maxSubArraySum(int arr[]) {

    // int maxsum = 0;

    // for (int i = 0; i < arr.length; i++) {
    // for (int j = i; j < arr.length; j++) {
    // int sum = 0;
    // for (int k = i; k <= j; k++) {

    // System.out.print(arr[k] + " ");

    // sum += arr[k];
    // if (maxsum < sum) {
    // maxsum = sum;
    // }
    // }
    // System.out.println("sum is : " + sum);

    // }

    // }
    // System.out.println("max sum of subarray is:" + maxsum);
    // }

    // prefixsum
    // public static void maxSubArraySum(int arr[]) {
    // int sum = 0;
    // int maxsum = Integer.MIN_VALUE;
    // int prefix[] = new int[arr.length]; //prefic array
    // prefix[0] = arr[0];
    // //calculate prefix array
    // for (int i = 1; i < prefix.length; i++) {
    // prefix[i] = prefix[i - 1] + arr[i];
    // }

    // for (int i = 0; i < arr.length; i++) {
    // for (int j = i; j < arr.length; j++) {

    // if(i==0){
    // sum=prefix[j];
    // }else{
    // sum= prefix[j] - prefix[i - 1];
    // }

    // if (maxsum < sum) {
    // maxsum = sum;
    // }
    // }
    // System.out.println("sum is : " + sum);

    // }

    // System.out.println("max sum of subarray is:" + maxsum);
    // }

    // kadane algorithm

    // public static void kadanesAlgo(int arr[]){
    // int ms=Integer.MIN_VALUE;
    // int cs=0;

    // for(int i=0;i<arr.length;i++){
    // cs=cs+arr[i];
    //
    // if(cs<0){
    // cs=0;
    // }
    // ms= Math.max(cs, ms);
    // }
    // System.out.println("maxmum subarray sum is"+ms);

    // }
    // more optimized kadane algorithm also valid for negative numbers
    // public static void kadanesAlgo(int arr[]) {
    // int ms = arr[0]; // Start with first element
    // int cs = arr[0];

    // for (int i = 1; i < arr.length; i++) {
    // // Either extend the current subarray or start new from arr[i]
    // cs = Math.max(arr[i], cs + arr[i]);
    // ms = Math.max(ms, cs);
    // }

    // System.out.println("maximum subarray sum is " + ms);
    // }

    // trapping rainwater

    public static int trappingRainwater(int height[]) {
        int n = height.length;
        // calculate leftmax boundary

        int leftmax[] = new int[n];
        leftmax[0] = height[0];
        for (int i = 1; i < n; i++) {
            leftmax[i] = Math.max(height[i], leftmax[i - 1]);
        }
        // calculate rightmax boundary
        int rightmax[] = new int[n];
        rightmax[n - 1] = height[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            rightmax[i] = Math.max(height[i], rightmax[i + 1]);
        }
        // loop

        int trappedwater = 0;
        for (int i = 0; i < n; i++) {
            int waterLevel = Math.min(leftmax[i], rightmax[i]);

            trappedwater += waterLevel - height[i]; // trapped water= waterlevel-height

        }
        return trappedwater;

    }

    // public static int stockPrediction(int prices[]){

    // int buyPrice=Integer.MAX_VALUE;
    // int maxProfit=0;

    // for(int i =0;i<prices.length;i++){
    // if(buyPrice<prices[i]){
    // int profit = prices[i]-buyPrice;
    // maxProfit=Math.max(maxProfit, profit);

    // }
    // else{
    // buyPrice=prices[i];
    // }
    // }
    // return maxProfit;
    // }

    public static void main(String[] args) {

        // int marks[]={1,2,3,5,6};
        // update(marks);
        // marks[0]=sc.nextInt();
        // marks[1]=sc.nextInt();
        // marks[2]=sc.nextInt();
        // marks[3]=sc.nextInt();
        // System.out.println(marks[0]);

        // marks[2]=100;
        // System.out.println( marks.length);
        // for(int i = 0;i<marks.length;i++){
        // System.out.print(marks[i]+"");
        // }

        // linear search
        // int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };

        // int key = 19;
        // int result= linearSearch(arr, key);
        // if(result==-1){
        // System.out.println( "not found");
        // }else{
        // System.out.println( "key is at index " + result);
        // }

        // String menu[]={"dosa","cholebhature","samosa","gulabjamun","halwa","litti"};
        // String key="samosa";

        // int result= linearSearch(menu, key);
        // if(result==-1){
        // System.out.println( "not found");
        // }else{
        // System.out.println( "key is at index " + result);
        // }

        // largest number in array
        // int arr[] = { -2, -4, -5, -8, -10, -12, 14 };
        // int arr[] = { 2, 4, 5, 8, 10, 12, 14 };
        // int arr2[]={-2,-3,4,-1,-2,1,5,-3};

        // int key = 10;
        // int result=largestNum(arr);
        // System.out.println( "largest value is "+result);
        // System.out.println("index for key is "+ binarySearch(arr, key));

        // reversedArr(arr);

        // for(int i=0;i<arr.length;i++){
        // System.out.print(arr[i] +" ");
        // }
        // System.out.println(" ");
        // pairedArr(arr);
        // subArrays(arr);
        // subArraysWithSum(arr);
        // maxSubArraySum(arr);
        // kadanesAlgo(arr);

        // trapping rainwater problem

        int height[] = {4,2,0,3,2,5 };
        int result= trappingRainwater(height);
        System.out.println(result);

        // int prices[]={7,1,5,3,6,4};

        // int result=stockPrediction(prices);
        // System.out.println(result);

        // array question return true if value appers atleat twise or return false

        // int nums[] = { 1, 2, 3, 4,2};
        // boolean istwice = false;
        // for (int i = 0; i < nums.length; i++) {
        // for (int j = i + 1; j < nums.length; j++) {
        // if (nums[i] == nums[j]) {
        // istwice = true;
        // }
        // }
        // }
        // if (istwice == true) {
        // System.out.println("true");
        // } else {
        // System.out.println("false");
        // }

        // int arr[] = { 4, 5, 6, 7, 0, 1, 2 };
        // int target = 9;
        // int result = linearSearch(arr, target);
        // System.out.println(result);

    }
}
