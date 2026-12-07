// 6 ms | 46.1 MB

class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        char[] arr = hamsters.toCharArray();
        int count = 0;

        for (int i = 0; i < n; i++) {

            if (arr[i] == '.' || arr[i] == 'B') {
                continue;
            }

            // Already fed by a bucket on the left
            if (i > 0 && arr[i - 1] == 'B') {
                continue;
            }

            // Place bucket on the right
            if (i + 1 < n && arr[i + 1] == '.') {
                arr[i + 1] = 'B';
                count++;
            }

            // Otherwise place bucket on the left
            else if (i > 0 && arr[i - 1] == '.') {
                arr[i - 1] = 'B';
                count++;
            }

            else {
                return -1;
            }
        }

        return count;
    }
}
