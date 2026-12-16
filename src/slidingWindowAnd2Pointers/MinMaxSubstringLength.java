package slidingWindowAnd2Pointers;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class MinMaxSubstringLength {
    // 3. Longest Substring Without Repeating Characters
    // TC: O(N) | SC: O(1)
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int[] seen = new int[256];
        Arrays.fill(seen, -1);
        int maxLen = 0;
        int l = 0;
        int r = 0;

        while(r < n){
            if(seen[s.charAt(r)] != -1){
                if(seen[s.charAt(r)] >= l){
                    l = seen[s.charAt(r)] + 1;
                }
            }
            int len = r - l + 1;
            maxLen = Math.max(len, maxLen);
            seen[s.charAt(r)] = r;
            r++;
        }
        return maxLen;
    }

    // 1004. Max Consecutive Ones III
    // TC: O(N) | SC: O(1)
    public int longestOnes(int[] nums, int k) {
        int n = nums.length;
        int l = 0, r = 0, maxLen = 0, len = 0, zeros = 0;
        while(r < n){
            if(nums[r] == 0) zeros++;
            if(zeros > k){
                if(nums[l] == 0) zeros--;
                l++;
            }
            if(zeros <= k){
                len = r - l + 1;
                maxLen = Math.max(maxLen, len);
            }
            r++;
        }
        return maxLen;
    }

    // 904. Fruit Into Baskets
    // TC: O(N) | SC: O(1)
    public int totalFruit(int[] fruits) {
        int n = fruits.length;
        int l = 0, r = 0, maxLen = 0;
        Map<Integer, Integer> count = new HashMap<>();
        while(r < n){
            count.put(fruits[r], count.getOrDefault(fruits[r], 0) + 1);
            if(count.size() > 2){
                count.put(fruits[l], count.get(fruits[l]) - 1);
                if (count.get(fruits[l]) == 0) {
                    count.remove(fruits[l]);
                }
                l++;
            }
            if(count.size() <= 2) maxLen = Math.max(maxLen, r - l + 1);
            r++;
        }
        return maxLen;
    }

    // 340. Longest Substring with At Most K Distinct Characters
    // TC: O(N) | SC: O(1)
    public int kDistinctChar(String s, int k) {
        int l = 0, r = 0, maxLen = 0;
        Map<Character, Integer> count = new HashMap<>();
        while(r < s.length()){
            count.put(s.charAt(r), count.getOrDefault(s.charAt(r), 0) + 1);
            if(count.size() > k){
                count.put(s.charAt(l), count.get(s.charAt(l)) - 1);
                if (count.get(s.charAt(l)) == 0) {
                    count.remove(s.charAt(l));
                }
                l++;
            }
            if(count.size() <= k) maxLen = Math.max(maxLen, r - l + 1);
            r++;
        }
        return maxLen;
    }

    // 424. Longest Repeating Character Replacement
    // TC: O(N) | SC: O(1)
    public int characterReplacement(String s, int k) {
        int l = 0, r = 0, maxLen = 0, maxFreq = 0;
        int[] count = new int[26];
        while(r < s.length()){
            count[s.charAt(r) - 'A']++;
            maxFreq = Math.max(maxFreq, count[s.charAt(r) - 'A']);
            if(r - l + 1 - maxFreq > k){
                count[s.charAt(l) - 'A']--;
                l++;
            }
            maxLen = Math.max(maxLen, r - l + 1);
            r++;
        }
        return maxLen;
    }

    // 76. Minimum Window Substring
    // TC: O(2N) + O(M) | SC: O(1)
    public String minWindow(String s, String t) {
        int n = s.length(), m = t.length();
        int l = 0, r = 0, count = 0, minLen = Integer.MAX_VALUE, sIndex = -1;
        int[] hash = new int[256];
        for(int i = 0; i < m; i++){
            hash[t.charAt(i)]++;
        }
        while(r < n){
            if(hash[s.charAt(r)] > 0) count++;
            hash[s.charAt(r)]--;
            while(count == m){
                if(r-l+1 < minLen){
                    minLen = r-l+1;
                    sIndex = l;
                }
                hash[s.charAt(l)]++;
                if(hash[s.charAt(l)] > 0) count--;
                l++;
            }
            r++;
        }
        return sIndex == -1 ? "" : s.substring(sIndex, sIndex + minLen);
    }
}
