// 0 ms | 33.6 MB
# include <bits/stdc++.h>
class Solution {
public:
    vector<int> toggleLightBulbs(vector<int>& bulbs) {
        array<int,101>arr={0};
        vector<int> v1;
        for(int x: bulbs){
            if(arr[x]==0){
                arr[x]=1;
            } else if (arr[x]==1){
                arr[x]=0;
            }
        }
        for(int i=0 ; i<101 ; i++){
            if(arr[i]==1){
                v1.push_back(i);
            }
        }
        return v1;
    }
};