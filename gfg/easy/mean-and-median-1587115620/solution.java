import java.util.Arrays;

class Solution {
    // Function to find median of the array elements
    public int median(int[] arr) {
        Arrays.sort(arr);
        int n = arr.length;

        // If length is odd, return the middle element
        if (n % 2 != 0) {
            return arr[n / 2];
        }

        // If length is even, return the floor average of the two middle elements
        return (arr[(n / 2) - 1] + arr[n / 2]) / 2;
    }

    // Function to find mean of the array elements
    public int mean(int[] arr) {
        long sum = 0; // Use long to prevent integer overflow
        for (int num : arr) {
            sum += num;
        }

        return (int) (sum / arr.length);
    }
}
