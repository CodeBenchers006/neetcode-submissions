class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        List<List<Integer>> res = new ArrayList<>();

        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {

            // Skip duplicate elements
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int leftpointer = i + 1;
            int rightpointer = nums.length - 1;

            while (leftpointer < rightpointer) {

                int sum = nums[i] + nums[leftpointer] + nums[rightpointer];

                if (sum == 0) {

                    res.add(List.of(
                        nums[i],
                        nums[leftpointer],
                        nums[rightpointer]
                    ));

                    leftpointer++;
                    rightpointer--;

                    // Skip duplicate left elements
                    while (leftpointer < rightpointer &&
                           nums[leftpointer] == nums[leftpointer - 1]) {
                        leftpointer++;
                    }

                    // Skip duplicate right elements
                    while (leftpointer < rightpointer &&
                           nums[rightpointer] == nums[rightpointer + 1]) {
                        rightpointer--;
                    }
                }
                else if (sum > 0) {
                    rightpointer--;
                }
                else {
                    leftpointer++;
                }
            }
        }

        return res;
    }
}