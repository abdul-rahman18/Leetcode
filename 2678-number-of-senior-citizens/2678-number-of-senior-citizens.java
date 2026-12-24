class Solution {
    public int countSeniors(String[] details) {
        int n = details.length;

        int cnt = 0;
        for(int i=0; i<n; i++){
            String str = details[i].substring(11,13);
            int age = Integer.parseInt(str);

            if(age > 60) cnt++;
        }

        return cnt;
    }
}