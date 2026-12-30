class Solution {
    public int countCharacters(String[] words, String chars) {
        char[] charsArr = new char[26];

        for(int i=0; i<chars.length(); i++){
            charsArr[chars.charAt(i) - 'a']++;
        }

        int sum = 0;
        for(String str : words){
            char[] strArr = new char[26];
            for(int i=0; i<str.length(); i++){
                strArr[str.charAt(i) - 'a']++;
            }

            int len = -1;
            for(int i=0; i<26; i++){
                if(strArr[i] > charsArr[i]){
                    len = 0;
                    break;
                }
            }

            if(len == -1) sum += str.length();
        }

        return sum;
    }
}