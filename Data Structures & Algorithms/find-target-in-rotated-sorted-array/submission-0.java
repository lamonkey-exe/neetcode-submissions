class Solution {
    public int search(int[] nums, int target) {
        int l = 0;
        int r = nums.length - 1;
        int res = -1;
        int pivot = 0;
        int l2 = 0;
        int r2 = nums.length - 1;

        // Find "pivot", the minimum where rotation ends
        while (l < r) {
            int mid = l + (r - l) / 2;

            if (nums[mid] > nums[r]) {
                l = mid + 1;
            } else if (nums[mid] <= nums[r]) {
                r = mid;
            }
        }

        pivot = l;
        l = 0;
        r = nums.length - 1;
        l2 = pivot;
        r2 = pivot;

        // Regular binary search on left segment
        while (l <= r2) {
            int mid = l + (r2 - l) / 2;

            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                l = mid + 1;
            } else if (nums[mid] > target) {
                r2 = mid - 1;
            }
        }

        // If still not found, regular binary search on right segment
        if (res == -1) {
            while (l2 <= r) {
                int mid = l2 + (r - l2) / 2;

                if (nums[mid] == target) {
                    return mid;
                } else if (nums[mid] < target) {
                    l2 = mid + 1;
                } else if (nums[mid] > target) {
                    r = mid - 1;
                }
            }
        }

        return res;
    }
}
