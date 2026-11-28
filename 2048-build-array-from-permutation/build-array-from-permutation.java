class Solution {
    public int[] buildArray(int[] nums) {
        ArrayList<Integer> list = new ArrayList<>();
        for(int i = 0; i<nums.length; i++)
        {
            list.add(nums[nums[i]]);
        }
        int[] ans = new int[list.size()];
        for(int i = 0; i<list.size(); i++)
        {
            ans[i] = list.get(i);
        }
        return ans;
    }
}