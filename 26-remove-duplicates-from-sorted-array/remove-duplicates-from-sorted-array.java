class Solution {
    public int removeDuplicates(int[] nums) {
        ArrayList<Integer> list = new ArrayList<>();
        for(int num:nums)
        {
                if(!list.contains(num))
                {
                list.add(num);
                }
        }
        int k = 0;
        for(int num:list)
        {
            nums[k] = num;
            k++;
        }
        return k;
      
        
    }
}