class Solution {
    public String longestCommonPrefix(String[] strs) {
        int n = strs.length;

        if(n == 1) return strs[0];
        
        int j = 0;
        String ans = "";

        for(int k=0; k<200; k++){
            boolean flag = false;
            for(int i=1; i<n; i++){
            if(strs[i].length() >= j+1 && strs[i-1].length() >= j+1){
                if(strs[i].charAt(j) != strs[i-1].charAt(j)) {
                    flag = true;
                    break;
                }
                else{
                    if(i == n-1) ans = ans + strs[i].charAt(j);
                }
            }
            else{
                flag = true;
                break;
            }
            }
            if(flag) break;
            j++;
        }

        return ans;
    }
}