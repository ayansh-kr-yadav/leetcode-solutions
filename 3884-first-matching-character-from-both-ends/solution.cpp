// 0 ms | 8.8 MB
class Solution {
public:
    int firstMatchingIndex(string s) {
        int count=0;
        int left=0; 
        int right= s.size()-1;
        while(right>=left){
            if(s[left]==s[right]){
                return count;
            }else {
                count++;
                left++;
                right--;
            }
        }
        return -1;
    }
};