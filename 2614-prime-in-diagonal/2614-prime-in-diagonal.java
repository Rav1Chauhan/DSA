class Solution {
    public int diagonalPrime(int[][] nums) {
        int max = 0;
        for (int i = 0; i < nums.length; i++) {
            max = Math.max(max, Math.max(isPrime(nums[i][i]), isPrime(nums[i][nums.length - i - 1])));
        }
        return max;
    }

    private int isPrime(int num) {
        if (num <= 1)
            return 0;
        int i = 1, c = 0;
        while (i * i <= num) {
            if (num % i == 0) {
                if (num / i != i) {
                    c += 2;
                } else {
                    c += 1;
                }
            }
            if (c > 2)
                return 0;
            i++;
        }

        return num;
    }
}