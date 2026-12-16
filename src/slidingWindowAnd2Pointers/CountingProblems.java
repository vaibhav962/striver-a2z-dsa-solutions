package slidingWindowAnd2Pointers;

import java.util.HashMap;
import java.util.Map;

public class CountingProblems {
    // 1358. Number of Substrings Containing All Three Characters
    // TC: O(N) | SC: O(1)
    public int numberOfSubstrings(String s) {
        int[] lastSeen = {-1, -1, -1};
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            lastSeen[s.charAt(i) - 'a'] = i;
            count += 1 + Math.min(lastSeen[0], Math.min(lastSeen[1], lastSeen[2]));
        }
        return count;
    }

    // 930. Binary Subarrays With Sum
    // TC: O(2 * 2N) | SC: O(1)
    public int numSubarraysWithSum(int[] nums, int goal) {
        return atMost(nums, goal) - atMost(nums, goal - 1);
    }

    private int atMost(int[] nums, int goal) {
        if (goal < 0) return 0;
        int left = 0, sum = 0, count = 0;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum > goal) {
                sum -= nums[left++];
            }
            count += right - left + 1;
        }
        return count;
    }

    // 1248. Count Number of Nice Subarrays
    public int numberOfSubarrays(int[] nums, int k) {
        return atMostOdd(nums, k) - atMostOdd(nums, k - 1);
    }
    private int atMostOdd(int[] nums, int k) {
        int left = 0, count = 0;
        for (int right = 0; right < nums.length; right++) {
            k -= nums[right] & 1;
            while (k < 0) {
                k += nums[left] & 1;
                left++;
            }
            count += right - left + 1;
        }
        return count;
    }

    // 992. Subarrays with K Different Integers
    // TC: O(2 * 2N) | SC: O(2N)
    public int subarraysWithKDistinct(int[] nums, int k) {
        return atMostK(nums, k) - atMostK(nums, k - 1);
    }

    private int atMostK(int[] nums, int k) {
        int l = 0, r = 0, count = 0;
        Map<Integer, Integer> mpp = new HashMap<>();

        while (r < nums.length) {
            mpp.put(nums[r], mpp.getOrDefault(nums[r], 0) + 1);

            while (mpp.size() > k) {
                mpp.put(nums[l], mpp.get(nums[l]) - 1);
                if (mpp.get(nums[l]) == 0) {
                    mpp.remove(nums[l]);
                }
                l++;
            }

            count += r - l + 1;
            r++;
        }
        return count;
    }
}
