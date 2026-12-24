class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;

        Map<Integer,Integer>mp = new HashMap<>();

        for(int i=0; i<n; i++){
            if(mp.containsKey(target - nums[i])){
                int a[] = new int[2];
                a[0] = i; a[1] = mp.get(target - nums[i]);
                return a;
            }

            mp.put(nums[i],i);
        }

        return new int[1];
    }
}