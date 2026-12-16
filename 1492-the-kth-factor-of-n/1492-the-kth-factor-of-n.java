class Solution {
    public int kthFactor(int n, int k) {
        int i = 1, c = 0;
        while (i * i <= n) {
            if (n % i == 0) {
                c++;
                if (c == k) {
                    return i;
                }
            }
            i++;
        }
        i--;
        while (i >= 1) {
            if (n % i == 0 && n / i != i) {
                c++;
                if (c == k) {
                    return n/i;
                }
            }
            i--;
        }
        return -1;
    }
}