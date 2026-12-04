// N/A | N/A
class Solution {
public:
    int nthUglyNumber(int n, int a, int b, int c) {
        vector<long> v;
        for (long i =1 ; i<=n*c ; i++ ){
            if(i%a==0 || i%b==0 || i%c==0){
                v.push_back(i);
            }
        }
        return v[n-1];
    }
};