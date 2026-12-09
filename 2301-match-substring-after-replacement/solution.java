// 105 ms | 45.9 MB
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] canReplace = new boolean[128][128];
        for (char[] m : mappings) {
            canReplace[m[0]][m[1]] = true;
        }

        int n = s.length(), m = sub.length();
        for (int i = 0; i <= n - m; i++) {
            boolean match = true;
            for (int j = 0; j < m; j++) {
                char sChar = s.charAt(i + j);
                char subChar = sub.charAt(j);
                if (sChar != subChar && !canReplace[subChar][sChar]) {
                    match = false;
                    break;
                }
            }
            if (match) return true;
        }
        return false;
    }
}
