// 631 ms | 323.3 MB

class Solution {
public:
    int maxProfit(int n, vector<vector<int>>& edges, vector<int>& score) {

        int total = 1 << n;

        vector<int> pre(n, 0);

        for (auto &e : edges) {
            int u = e[0];
            int v = e[1];

            pre[v] |= (1 << u);
        }

        vector<long long> dp(total, LLONG_MIN);
        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == LLONG_MIN) continue;

            int pos = __builtin_popcount(mask) + 1;

            for (int i = 0; i < n; i++) {

                if (mask & (1 << i)) continue;

                if ((mask & pre[i]) != pre[i]) continue;

                int newMask = mask | (1 << i);

                long long profit = 1LL * score[i] * pos;

                dp[newMask] = max(
                    dp[newMask],
                    dp[mask] + profit
                );
            }
        }

        return dp[total - 1];
    }
};
