import java.util.Arrays;

class Solution {
    public String largestNumber(int[] nums) {
        String[] strs = new String[nums.length];
        for (int i = 0; i < nums.length; i++) {
            strs[i] = String.valueOf(nums[i]);
        }

        // Sort descending based on concatenated order: "9" + "34" ("934") > "34" + "9" ("349")
        Arrays.sort(strs, (a, b) -> (b + a).compareTo(a + b));

        // Edge case: if the largest number is "0", the entire array consists of zeros
        if (strs[0].equals("0")) {
            return "0";
        }

        StringBuilder result = new StringBuilder();
        for (String s : strs) {
            result.append(s);
        }

        return result.toString();
    }
}
