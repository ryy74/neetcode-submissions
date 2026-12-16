class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int left = 0;
        int right = nums1.length;

        while (left <= right) {
            int mid = (left + right) / 2; // the # of elements being considered from nums1
            int j = (nums1.length + nums2.length + 1) / 2 - mid; // the # of elements from nums2

            int aL = mid == 0 ? Integer.MIN_VALUE : nums1[mid - 1]; 
            int aR = mid == nums1.length ? Integer.MAX_VALUE : nums1[mid];
            int bL = j == 0 ? Integer.MIN_VALUE : nums2[j - 1];
            int bR = j == nums2.length ? Integer.MAX_VALUE : nums2[j];

            if (bR >= aL && aR >= bL) {
                if ((nums1.length + nums2.length) % 2 == 0) {
                    return ((double) Math.max(aL, bL) + Math.min(aR, bR)) / 2;
                } else {
                    return Math.max(aL, bL);
                }
            } else if (bR < aL) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        throw new IllegalArgumentException();
    }
}
