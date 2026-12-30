class Solution {
    public boolean isEven(int a, int b){
        if(a%2==0 && b%2==0) return true;
        return false;
    }

    public boolean isOdd(int a, int b){
        if(a%2!=0 && b%2!=0) return true;
        return false;
    }

    public boolean isArraySpecial(int[] nums) {
        int n = nums.length;

        for(int i=1; i<n; i++){
            if(isEven(nums[i-1],nums[i]) || isOdd(nums[i-1],nums[i])) return false;
        }

        return true;
    }
}