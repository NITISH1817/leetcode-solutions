class Solution {
    public List<List<Integer>> subsets(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();

        backtrack(nums, 0, new ArrayList<>(), result);

        return result;
    }

    public void backtrack(int[] nums, int index,
                          List<Integer> current,
                          List<List<Integer>> result) {

        if(index == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        // Include current element
        current.add(nums[index]);
        backtrack(nums, index + 1, current, result);

        // Remove current element
        current.remove(current.size() - 1);

        // Don't include current element
        backtrack(nums, index + 1, current, result);
    }
}