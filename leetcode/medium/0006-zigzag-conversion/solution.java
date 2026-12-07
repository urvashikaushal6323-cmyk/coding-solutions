class Solution {
    public String convert(String s, int numRows) {
        // Edge case: if there is only 1 row, or fewer characters than rows, no zigzag occurs
        if (numRows == 1 || s.length() <= numRows) {
            return s;
        }

        // Create a StringBuilder for each row
        StringBuilder[] rows = new StringBuilder[numRows];
        for (int i = 0; i < numRows; i++) {
            rows[i] = new StringBuilder();
        }

        int currentRow = 0;
        boolean goingDown = false;

        // Place each character into its corresponding row
        for (char c : s.toCharArray()) {
            rows[currentRow].append(c);

            // Reverse direction when hitting the top (row 0) or bottom (row numRows - 1)
            if (currentRow == 0 || currentRow == numRows - 1) {
                goingDown = !goingDown;
            }

            // Move down (+1) or up (-1)
            currentRow += goingDown ? 1 : -1;
        }

        // Combine all rows into one final string
        StringBuilder result = new StringBuilder();
        for (StringBuilder row : rows) {
            result.append(row);
        }

        return result.toString();
    }
}
