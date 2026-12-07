import java.util.Scanner;
public class QuickSelectKSmallLarge {
    //partition method
    public static int partition(int arr[], int low, int high){
        //choosing last element as pivot
        int pivot = arr[high];
        //setting index before the first element
        int i = low - 1;
        //cheking all elements before the pivot
        for (int j = low; j < high; j++){
            //cheking if current element smaller then pivot
            if(arr[j] < pivot){
                i++;
                //swaping the elements
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        //placing the pivot in correct position
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        //returning pivot index
        return i + 1;
    }
    //quickSelect method
    public static int quickSelect(int[] arr, int low, int high, int targetIndex){
        while(low <= high){
            //finding pivot position
            int pivotIndex = partition(arr, low, high);
            //cheking if pivot is the target element
            if(pivotIndex == targetIndex){
                return arr[pivotIndex];
            } else if (targetIndex < pivotIndex) {
                high = pivotIndex - 1;
            } else {
                low = pivotIndex + 1;
            }
        }
        return -1;
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        //getting number of elements from user
        System.out.print("Enter the number of elements: ");
        int n = input.nextInt();
        //creating array
        int[] arr = new int[n];
        //getting array elements from user
        System.out.println("Enter the array elements: ");
        for(int i = 0; i < n; i++){
            arr[i] = input.nextInt();
        }
        System.out.print("Enter the value of k: ");
        int k = input.nextInt();
        //cheking if k is valid
        if(k < 1 || k > n){
            System.out.println("Invalid value of k!");
        } else{
            //find the indeks of k smallest element
            int smallestIndex = k - 1;
            //find the index of k largest element
            int largestIndex = n - k;
            //creating copies of original array
            int[] arr1 = arr.clone();
            int[] arr2 = arr.clone();
            //finf the k smallest and largest elements
            int kthSmallest = quickSelect(arr1, 0, n - 1 , smallestIndex);
            int kthLargest = quickSelect(arr2, 0, n - 1, largestIndex);
            //display the result
            System.out.println(k + "th smallest element: " + kthSmallest);
            System.out.println(k + "th largest element: " + kthLargest);
        }
        input.close();
    }
}
