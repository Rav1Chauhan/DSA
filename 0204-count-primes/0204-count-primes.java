class Solution {
    public int countPrimes(int n) {
        int[] factors = new int[n];
        int c = 0;
        for (int i = 1; i < n; i++) {
            for (int j = i; j < n; j += i) {
                factors[j]++;
            }
            if (factors[i] == 2) {
                c++;
            }
        }
        return c;
    }

}