class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;

        int[] newArray = new int[2*n];
        for(int i=0; i<2*n; i++){
            newArray[i] = nums[i%n];
        }

        return newArray;
    }
}