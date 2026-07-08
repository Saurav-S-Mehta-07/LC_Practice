package Basics;
import java.util.*;
public class index {

    public static void printArr(int[] arr){
        System.out.println();
        for(int n : arr){
            System.out.print(n + " ");
        }
        System.out.println();
    }

    public static void bubbleSort(int arr[]){
        int n = arr.length;
        int swap = 0;
        for(int i = 0; i<n-1; i++){
            swap = 0;
            for(int j = 0; j<n-i-1; j++){
                  if(arr[j] > arr[j+1]){
                    swap(arr, j, j+1);
                    swap = 1;
                  }
            }
            if(swap==0){
                return;
            }
        }
    }



    private static void swap(int[] arr, int idx1, int idx2){
        int temp = arr[idx1];
        arr[idx1] = arr[idx2];
        arr[idx2] = temp;

    }

    public static void selectionSort(int arr[]){
        int n = arr.length;
        for(int i = 0; i<n-1; i++){
           int smallest = i;
           for(int j = i+1; j<n; j++){
             if(arr[j] < arr[smallest]){
                smallest = j;
             }
           }
           if(i!=smallest) swap(arr, i, smallest);
        }
    }

    public static void insertionSort(int[] arr){
        int n = arr.length;
        if(n==0 || n==1) return;

        for(int i = 1; i<n; i++){
            int pivot = arr[i];
            int j = i-1;
            while(j>=0 && arr[j]>pivot){
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = pivot;
        }
    }

    public static void inbuildSort(int[] arr){
        System.out.print("ascending sorted using inbuilt : ");
        Arrays.sort(arr);
    }

    public static void countSort(int[] arr){
        int largest = Integer.MIN_VALUE;
        for(int i = 0; i<arr.length; i++){
            largest = Math.max(largest, arr[i]);
        }

        int[] count = new int[largest+1];

        for(int i = 0; i<arr.length; i++){
            count[arr[i]]++;
        }

        int k = 0;
        for(int i = 0; i<count.length; i++){
            while(count[i] > 0){
                arr[k] = i;
                k++;
                count[i]--;
            }
        }
    }

    public static void main(String[] args) {
        int arr[] = {4, 3, 5, 2,1};
        printArr(arr);
        countSort(arr);
        printArr(arr);
    }
}
