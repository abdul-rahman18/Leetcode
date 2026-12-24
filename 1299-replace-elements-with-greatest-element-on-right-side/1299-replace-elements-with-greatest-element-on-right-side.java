class Solution {
    public int[] replaceElements(int[] arr) {
        int n = arr.length;

        int mx = -1;

        for(int i=n-1; i>=0; i--){
            int element = arr[i];
            arr[i] = mx;
            mx = Math.max(mx, element);
        }

        return arr;
    }
}