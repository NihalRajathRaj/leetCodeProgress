class Solution {
    public int maximumWealth(int[][] A) {
        int result = Integer.MIN_VALUE;
        for (int[] person : A){
            int sum = 0;
            for (int money : person)
                sum += money;
            result = Math.max(result, sum);
        }
        return result;
    }
}