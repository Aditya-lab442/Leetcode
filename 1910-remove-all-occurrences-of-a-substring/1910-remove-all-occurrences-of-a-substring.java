class Solution {
    public String removeOccurrences(String s, String part) {
        while (s.indexOf(part) != -1 && s.length() > 0) {
            s = s.substring(0, s.indexOf(part)) + s.substring(s.indexOf(part) + part.length(), s.length());
        }
        return s;
    }
}