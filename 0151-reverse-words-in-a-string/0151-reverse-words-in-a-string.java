class Solution {
    public String reverseWords(String s) {
        s = s.trim();
        String[] temp = s.split("\\s+");
        String ans = "";
        for (int i = temp.length - 1; i >= 0; i--) {
            temp[i] = temp[i].trim();
            ans += temp[i];
            ans += " ";

        }
        return ans.trim();
    }
}