class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;

        int[] newArray = new int[2*n];
        for(int i=0; i<n; i++){
            newArray[i] = newArray[n+i] = nums[i];
        }

        return newArray;
    }
}