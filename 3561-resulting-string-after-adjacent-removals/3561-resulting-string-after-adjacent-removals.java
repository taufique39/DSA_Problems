class Solution {
    public String resultingString(String s) {
        StringBuilder result = new StringBuilder();

        for (char ch : s.toCharArray()) {
            int n = result.length();

            if (n > 0 &&
                (Math.abs(result.charAt(n - 1) - ch) == 1 ||
                 Math.abs(result.charAt(n - 1) - ch) == 25)) {
                result.deleteCharAt(n - 1);
            } else {
                result.append(ch);
            }
        }

        return result.toString();
    }
}