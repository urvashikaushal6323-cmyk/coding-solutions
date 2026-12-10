# Mean And Median of Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array of positive integer  **arr[]**. Find the mean and median of the array.  Where mean is the average value of the given array, median is the average of the two middle elements.

 **Note:** Return the floor value of  **mean** and  **median.** 

 **Examples:** 

```
Input: arr[] = [1, 2, 19, 28, 5]
Output: 11 5
Explanation: mean is (1 + 2 + 19  + 28  + 5)/5 = 11.
median is 5 (middle element after sorting)

```

```
Input: arr[] = [2, 8, 3, 4]
Output: 4 3
Explanation: mean is floor ((2 + 8 + 3 + 4)/4) = 4.
median is floor ((3 + 4)/2) = 3
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T16:19:35.793Z  

```java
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

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/mean-and-median-1587115620/1)