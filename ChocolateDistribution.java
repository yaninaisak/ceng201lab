import java.util.Scanner;
import java.util.Arrays;
public class ChocolateDistribution {
    //sorting the array
    public static void mergeSort(int[] arr, int left, int right){
        if(left < right){
            //finding middle
            int mid = (left + right) / 2;
            //sorting left half
            mergeSort(arr, left, mid);
            //sorting right half
            mergeSort(arr, mid + 1, right);
            //merging both halves
            merge(arr, left, mid, right);
        }
    }
    // merging two sorted parts
    public static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        int[] L = new int[n1];
        int[] R = new int[n2];
        // copying elements
        for (int i = 0; i < n1; i++) {
            L[i] = arr[left + i];
        }
        for (int j = 0; j < n2; j++) {
            R[j] = arr[mid + 1 + j];
        }
        int i = 0;
        int j = 0;
        int k = left;
        // comparing elements
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }
        // copying remaining elements from left
        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }
        // copying remaining elements from right
        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }
    //finding the best packets
    public static int[] findMinDifference(int[] arr, int m){
        int n = arr.length;
        //cheking the number of packets
        if(m <= 0 || m > n){
            return null;
        }
        //sorting the array
        mergeSort(arr, 0, n-1);
        int minDifference = Integer.MAX_VALUE;
        int startIndex = 0;
        //cheking groups
        for (int i = 0; i <= n - m; i++){
            int difference = arr[i + m - 1] - arr[i];
            if(difference < minDifference){
                minDifference = difference;
                startIndex = i;
            }
        }
        //creating selected array
        int[] selected = new int[m];
        //copying selected packets
        for(int i = 0; i < m; i++){
            selected[i] = arr[startIndex + i];
        }
        return selected;
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter total number of chocolate packets: ");
        int n = input.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the chocolates in each packet: ");
        for(int i = 0; i < n; i++){
            arr[i] = input.nextInt();
        }
        System.out.println("Enter number of packets to select: ");
        int m = input.nextInt();
        int[] selected = findMinDifference(arr, m);
        if(selected == null){
            System.out.println("Invalid number of packets!");
        }else{
            int minDifference = selected[m - 1] - selected[0];
            System.out.println("Selected packets: " + Arrays.toString(selected));
            System.out.println("Minimum difference: " + minDifference);
        }
        input.close();
    }
}
/*
Questions and Answers:
1. What is the time complexity of Merge Sort and examining consecutive groups?
Answer:
Merge Sort: O(n log n)
Examining consecutive groups: O(n)
2. Why is Merge Sort O(n log n)?
Answer:
Because the array is divided into halves, creating log n levels, and merging takes O(n) time at each level.
3. Why is examining the groups O(n)?
Answer:
Because we check each possible group only once, and there are n - m + 1 groups.
*/
