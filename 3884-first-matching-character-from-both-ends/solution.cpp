// 0 ms | 8.6 MB
class Solution {
public:
    int firstMatchingIndex(string s) {
       
        int left=0; 
        int right= s.size()-1;
        while(right>=left){
            if(s[left]==s[right]){
                return left;
            }
            left++;
            right--;
        }
        return -1;
    }
};