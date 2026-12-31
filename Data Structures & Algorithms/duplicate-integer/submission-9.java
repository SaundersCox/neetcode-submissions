class Solution {
    public boolean hasDuplicate(int[] nums) {
        // dupe -> true
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            if (!set.add(num)) {
                return true;
            }
        }
        return false;
    }
}