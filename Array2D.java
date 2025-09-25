import java.util.Arrays;
import java.util.Scanner;

public class Array2D {

    // public static int findmatrix(int matrix[][]) {

    // int min = Integer.MAX_VALUE;
    // for (int i = 0; i < matrix.length; i++) {
    // for (int j = 0; j < matrix[0].length; j++) {
    // if (matrix[i][j] < min) {
    // min = matrix[i][j];

    // }
    // }

    // }
    // return min;

    // }

    // spiral matrix
    // public static void PrintSpiral(int matrix[][]) {
    // int startRow = 0;
    // int startCol = 0;
    // int endRow = matrix.length - 1;
    // int endCol = matrix[0].length - 1;

    // while (startRow <= endRow && startCol <= endCol) {
    // // top
    // for (int j = startCol; j <= endCol; j++) {
    // System.out.print(matrix[startRow][j] + " ");
    // }
    // // right

    // for (int i = startRow + 1; i <= endRow; i++) {
    // System.out.print(matrix[i][endCol] +" ");
    // }
    // // bottom
    // if (startRow == endRow) {
    // break;
    // }
    // for (int j = endCol - 1; j >= startCol; j--) {
    // System.out.print(matrix[endRow][j]+" ");
    // }
    // // left
    // if (startCol == endCol) {
    // break;
    // }
    // for (int i = endRow - 1; i >= startRow + 1; i--) {
    // System.out.print(matrix[i][startCol] +" ");
    // }
    // startCol++;
    // startRow++;
    // endCol--;
    // endRow--;
    // }
    // System.out.println();

    // }

    // diagnoal sum

    // public static int diagnoalsum(int matrix[][]){
    // int sum=0;
    // int n= matrix.length;
    // int m= matrix[0].length;

    // for(int i =0;i<n;i++){
    // for(int j=0;j<m;j++){
    // if(i==j ){
    // sum+=matrix[i][j];
    // }
    // else if(i+j==m-1){
    // sum+=matrix[i][j];
    // }

    // }
    // }

    // 2nd approach with less time complexitty
    // for(int i=0;i<n;i++){
    // //pd
    // sum+=matrix[i][i];
    // //sd
    // if(i!=n-1-i){
    // sum+=matrix[i][n-1-i];
    // }
    // }
    // return sum;
    // }

    // public static boolean searchSortedMatrix(int matrix[][], int key) {
    // int row = 0;
    // int col = matrix[0].length - 1;

    // while (row < matrix.length && col >= 0) {
    // if (matrix[row][col] == key) {
    // System.out.println("key found at" + row + "," + col);
    // return true;
    // } else if (key < matrix[row][col]) {
    // col--;
    // } else {
    // row++;
    // }

    // }
    // System.out.println("key noot found");
    // return false;
    // }

    public static boolean searchSortedMatrix(int matrix[][], int key) {
        int row = 0;
        int col = matrix[0].length - 1;

        while (row < matrix.length && col >= 0) {
            if (matrix[row][col] == key) {
                System.out.println("key found at" + row + "," + col);
                return true;
            } else if (key > matrix[row][col]) {
                row++;
            } else {
                col--;
            }

        }
        System.out.println("key noot found");
        return false;
    }

    public static void main(String[] args) {
        // int matrix[][] = new int[3][3];

        // Scanner sc = new Scanner(System.in);
        // int n = matrix.length;
        // int m = matrix[0].length;
        // for (int i = 0; i < n; i++) {
        // for (int j = 0; j < m; j++) {
        // matrix[i][j] = sc.nextInt();
        // }
        // }

        // for (int i = 0; i < n; i++) {
        // for (int j = 0; j < m; j++) {
        // System.out.print(matrix[i][j] + " ");
        // }
        // System.out.println();
        // }
        // int r= findmatrix(matrix);
        // System.out.println("maxm is "+ r);
        // System.out.println(Arrays.deepToString(matrix));

        // ques: spiral matrix

        // int matrix[][] = {
        // { 1, 2, 3, 6 },
        // { 5, 6, 7, 8 },
        // { 9, 10, 11, 12 },
        // { 13, 14, 15, 16 }
        // // };
        // int key = 1;

        // PrintSpiral(matrix);
        // int res= diagnoalsum(matrix);
        // System.out.println(res);
        // searchSortedMatrix(matrix, key);

        // Question 1 Print the number of 7’s that are
        // in the 2d array. Example :
        // Input - int array = ( (4,7,8},(8,8,7} };
        // Output - 2

        // int matrix[][] = {
        // { 1, 7, 3, },
        // { 5, 8, 1, },
        // };
        // int n = matrix.length;
        // int m = matrix[0].length;
        // int counter = 0;
        // for (int i = 0; i < n; i++) {
        // for (int j = 0; j < m; j++) {
        // if (matrix[i][j] == 7) {
        // counter++;
        // }
        // }

        // }
        // System.out.println(counter);

        // Question 2 : Print out the sum of the numbers in the second row of the “nums"
        // array.
        // Example :
        // Input - int nums = ( (1,4,9},(11,4,3},{2,2,3} };
        // Output - 18

        // int matrix[][] = {
        // { 1, 7, 3 },
        // { 5, 8, 1 },
        // { 8, 2, 1 }
        // };

        // int sum=0;
        // for(int j=0;j<matrix[0].length;j++){
        // sum+=matrix[1][j];
        // }
        // System.out.println(sum);.

        // Question 3 : Write a program to Find Transpose of Matrix
        // What is Transpose? Transpose of a matrix is the process of swapping the rows
        // to columns.
        // For a 2x3 matrix,


 int matrix[][] =
       {
        { 1, 7, 3 },
        { 5, 8, 1 },
        
      };
      int rows=matrix.length;
      int col=matrix[0].length;
      int tranpose[][]= new int[col][rows];

      for(int i=0;i<rows;i++){
        for(int j=0;j<col;j++){
            tranpose[j][i]=matrix[i][j];
        }
      }

 System.out.println(Arrays.deepToString(tranpose));
    }
}
