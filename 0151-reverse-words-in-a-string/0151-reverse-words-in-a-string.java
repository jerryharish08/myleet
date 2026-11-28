class Solution {
    public String reverseWords(String s) {
        StringBuilder result = new StringBuilder();
        int i = s.length() - 1;

        while (i >= 0) {
            // Skip trailing or multiple spaces
            while (i >= 0 && s.charAt(i) == ' ') {
                i--;
            }
            if (i < 0) {
                break;
            }

            // Mark the end of the current word and scan left to its start
            int j = i;
            while (i >= 0 && s.charAt(i) != ' ') {
                i--;
            }

            // Append a single space between words
            if (result.length() > 0) {
                result.append(' ');
            }

            // Append the word using substring(i + 1, j + 1)
            result.append(s, i + 1, j + 1);
        }

        return result.toString();
    }

}