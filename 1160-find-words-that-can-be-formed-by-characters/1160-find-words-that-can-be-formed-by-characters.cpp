class Solution {
public:
    int countCharacters(vector<string>& words, string chars) {

        vector<int>charsArr(26,0);
        for(auto& s : chars){
            charsArr[s - 'a']++;
        }

        int sum = 0;
        for(auto& str : words){
            vector<int>strArr(26,0);
            for(int i=0; i<str.size(); i++){
                strArr[str[i] - 'a']++;
            }

            int len = -1;
            for(int i=0; i<26; i++){
                if(strArr[i] > charsArr[i]){
                    len = 0;
                    break;
                }
            }

            if(len == -1) sum += str.size();
        }

        return sum;
    }
};