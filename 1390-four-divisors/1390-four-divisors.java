class Solution {
    public int sumFourDivisors(int[] nums) {
        int ans = 0;
        for (int i = 0; i < nums.length; i++) {
            ans += factorSum(nums[i]);
        }
        return ans;
    }

    private int factorSum(int num) {
        int i = 1, sum = 0, c = 0;
        while (i * i <= num) {
            if (num % i == 0) {
                if (num / i != i) {
                    c += 2;
                    sum += i + num / i;
                } else {
                    c += 1;
                    sum += i;
                }
            }

            if (c > 4) {
                return 0;
            }

            i++;
        }
        if (c == 4) {
            return sum;
        } else {
            return 0;
        }
    }
}