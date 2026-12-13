class Solution {
    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();

        for (int i = 1; i < arr.length; i += 2) {
            int shift = arr[i] - '0';
            int value = arr[i - 1] + shift;
            char ch = (char) value;
            arr[i] = ch;
        }

        return new String(arr);
    }
}