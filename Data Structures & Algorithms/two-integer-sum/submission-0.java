class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> hash = new HashMap<Integer, Integer>();
        int valindex = 0;
        int originindex = 0;

        for (int i = 0; i < nums.length; i++) {
            int val = target - nums[i];
            if (hash.containsKey(val)) {
                valindex = hash.get(val);
                originindex = i;
            }

            hash.put(nums[i], i);
        }
        
       int[] array = {valindex, originindex};
       return array;
    }
}
