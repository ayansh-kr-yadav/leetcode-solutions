// 30 ms | 288.9 MB

class Solution {
public:
    int minLights(vector<int>& lights) {
        int n = lights.size();

        vector<int> diff(n + 1, 0);

        // Mark positions illuminated by existing bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = max(0, i - lights[i]);
                int r = min(n - 1, i + lights[i]);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        // Build illumination array
        vector<int> lit(n, 0);
        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum += diff[i];
            lit[i] = (sum > 0);
        }

        int ans = 0;
        int covered = -1;

        // Greedy: left to right
        for (int i = 0; i < n; i++) {

            if (lit[i] || i <= covered) {
                continue;
            }

            // Install additional bulb
            int pos = min(i + 1, n - 1);

            ans++;

            // New bulb covers pos-1 to pos+1
            covered = min(n - 1, pos + 1);
        }

        return ans;
    }
};
