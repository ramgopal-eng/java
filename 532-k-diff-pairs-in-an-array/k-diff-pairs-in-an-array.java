class Solution {
    public int findPairs(int[] nums, int k) {
        int n = nums.length;
        int count = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int ele : nums) {
            if (map.containsKey(ele)) {
                int x = map.get(ele);
                map.put(ele, x + 1);
            } else {
                map.put(ele, 1);
            }
        }
        for (int ele : map.keySet()) {
            if (k == 0) {
                if (map.get(ele) > 1) {
                    count++;
                }
            } else {
                if (map.containsKey(ele + k))
                    count++;
            }
        }
        return count;
    }
}