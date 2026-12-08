class Solution {
    public int smallestEvenMultiple(int n) {
        if (n <= 2) {
            return 2;
        }
        int i = n;
        while (true) {
            if (i % n == 0 && i % 2 == 0) {
                return i;
            }
            i++;
        }
    }
}