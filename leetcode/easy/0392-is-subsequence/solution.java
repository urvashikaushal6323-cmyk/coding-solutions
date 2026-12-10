class Solution {
    public boolean isSubsequence(String s, String t) {
        int i = 0;   // pointer in s
        int j = 0;   // pointer in t

        while (i < s.length() && j < t.length()) {
            if (s.charAt(i) == t.charAt(j)) {
                i++;          // matched, look for the next character of s
            }
            j++;              // t always moves forward
        }
        return i == s.length();   // true if every character of s was matched
    }
}