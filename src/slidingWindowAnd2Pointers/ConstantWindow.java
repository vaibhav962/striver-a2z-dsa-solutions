package slidingWindowAnd2Pointers;

public class ConstantWindow {
    // 1423. Maximum Points You Can Obtain from Cards
    // TC: O(2*k) | SC: O(1)
    public int maxScore(int[] cardPoints, int k) {
        int leftSum = 0, rightSum = 0, maxSum = 0;
        for(int i = 0; i < k; i++){
            leftSum += cardPoints[i];
        }
        maxSum = leftSum;

        int rightIndex = cardPoints.length - 1;
        for(int i = k-1; i >= 0; i--){
            leftSum = leftSum - cardPoints[i];
            rightSum += cardPoints[rightIndex];
            maxSum = Math.max(maxSum, leftSum + rightSum);
            rightIndex--;
        }
        return maxSum;
    }
}
