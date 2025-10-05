//485. Max Consecutive Ones 
//https://leetcode.com/problems/max-consecutive-ones/
class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int Ones = 0;
        int Max = 0;
        
        for (int N = 0; N < nums.length; N++) {
            Ones++;
            if (nums[N] == 0) {
                Ones = 0;
            } else if (Ones > Max) {
                Max = Ones;
            }
        }
        return Max;
        
    }
}
