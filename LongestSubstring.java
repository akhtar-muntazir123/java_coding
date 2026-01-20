import java.util.HashMap;
import java.util.*;

public class LongestSubstring {
    // longest k substring
    public static void main(String args[]) {
        String s = "aabacebebebe";
        String sub = "";
        // initializing the left pointer with 0;
        int l = 0, maxLen = 0;
        int k = 3;

        Map<Character, Integer> map = new HashMap<>();

        for (int r = 0; r < s.length(); r++) {
            char ch = s.charAt(r);
            map.put(ch, map.getOrDefault(ch, 0) + 1);

            // shrink the window size if distinct characters exceeds k
            while (map.size() > k) {
                char leftChar = s.charAt(l);
                map.put(leftChar, map.get(leftChar) - 1);
                // removing the left character
                if (map.get(leftChar) == 0) {
                    map.remove(leftChar);
                }
                l++;
            }

            if (map.size() == k) {
                maxLen = Math.max(maxLen, r - l + 1);
            }

        }
        System.out.println("maximum size=" + maxLen);

    }
}
