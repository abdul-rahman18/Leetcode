class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int n = nums.length;

        int mx = 0;
        int cnt = 0;
        for(int i=0; i<n; i++){
            if(nums[i] == 1) cnt++;
            else{
                mx = Math.max(mx,cnt);
                cnt = 0;
            }
        }

        mx = Math.max(mx,cnt);

        return mx;
    }
}