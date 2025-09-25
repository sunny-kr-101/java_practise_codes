import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

public class Sorting {

    // public static void bubblesort(int arr[]) {
    //     for (int turn = 0; turn < arr.length - 1; turn++) {

    //         for (int j = 0; j < arr.length - 1 - turn; j++) {
    //             if (arr[j] > arr[j + 1]) {
    //                 int temp = arr[j];
    //                 arr[j] = arr[j + 1];
    //                 arr[j + 1] = temp;

    //             }
    //         }

    //     }
    // }

    // optimized bubble sort for best case when array is already sorted

    // public static void bubblesort(int arr[]) {
    // for (int turn = 0; turn < arr.length - 1; turn++) {
    // int swap = 0;
    // for (int j = 0; j < arr.length - 1 - turn; j++) {
    // if (arr[j] > arr[j + 1]) {
    // int temp = arr[j];
    // arr[j] = arr[j + 1];
    // arr[j + 1] = temp;
    // swap++;
    // }
    // }

    // System.out.println("total swap :" + swap);
    // if (swap == 0) {
    // break;

    // }
    // }

    // }

    // public static void selectionsort(int arr[]){
    // for(int turn=0;turn<arr.length-1;turn++){
    // int min= turn;
    // for(int j=turn+1;j<arr.length;j++){
    // if(arr[j]<arr[min]){
    // min=j;
    // }
    // }
    // int temp=arr[min];
    // arr[min]=arr[turn];
    // arr[turn]=temp;
    // }
    // }

    public static void insertionSort(int arr[]) {

        for (int i = 1; i < arr.length; i++) {
            int curr = arr[i];
            int prev = i - 1;
            while (prev >= 0 && arr[prev] > curr) {
                arr[prev + 1] = arr[prev];
                prev--;
            }
            arr[prev + 1] = curr;
        }
    }

    public static void countingSort(int arr[]) {
        int largest = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            largest = Math.max(largest, arr[i]);
        }

        int count[] = new int[largest + 1];
        for (int i = 0; i < arr.length; i++) {
            count[arr[i]]++;
        }

        // sorting
        int j = 0;
        for (int i = 0; i < count.length; i++) {
            while (count[i] > 0) {
                arr[j] = i;
                j++;
                count[i]--;
            }
        }

    }

    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 1, 2, 2, 1, 3, 33, 5, 6, };
        // bubblesort(arr);
        // System.out.println("sorted array "+Arrays.toString(arr));
        // for (int i = 0; i < arr.length; i++) {
        // System.out.print(arr[i] + " ");
        // }
        //

        countingSort(arr);
        System.out.println(Arrays.toString(arr));
        // Arrays.sort(arr );
        // Arrays.sort(arr,Collections.reverseOrder());
        // System.out.println(Arrays.toString(arr));
    }
}
