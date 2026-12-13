class Solution {
    public int findNumbers(int[] nums) {
        if (nums.length == 0)   return 0;
        int count = 0;
        for (int num : nums){
            if (isEven(num))   count++;
        }
        return count;
    }
    static boolean isEven(int num){
        int digits = 0;
        while (num > 0){
            digits++;
            num /= 10;
        }
        return (digits % 2 == 0);
    }
}