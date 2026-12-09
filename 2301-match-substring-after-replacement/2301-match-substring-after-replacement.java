
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        boolean[][] map = new boolean[128][128];

        // Store allowed mappings
        for (char[] m : mappings) {
            map[m[0]][m[1]] = true;
        }

        // Check every possible starting position
        for (int i = 0; i <= s.length() - sub.length(); i++) {

            boolean match = true;

            // Compare characters
            for (int j = 0; j < sub.length(); j++) {

                char a = s.charAt(i + j);
                char b = sub.charAt(j);

                // Characters must be equal or replacement must be allowed
                if (a != b && !map[b][a]) {
                    match = false;
                    break;
                }
            }

            if (match) {
                return true;
            }
        }

        return false;
    }
}
