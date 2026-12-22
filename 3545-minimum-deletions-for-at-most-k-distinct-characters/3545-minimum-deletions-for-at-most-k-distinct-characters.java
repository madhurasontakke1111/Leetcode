
import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {

        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        Arrays.sort(freq);

        int count = 0;
        int deletions = 0;

        // Count distinct characters
        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                count++;
            }
        }

        // If distinct characters are already <= k
        if (count <= k) {
            return 0;
        }

        // Remove characters with smallest frequencies
        int remove = count - k;

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0 && remove > 0) {
                deletions += freq[i];
                remove--;
            }
        }

        return deletions;
    }
}
