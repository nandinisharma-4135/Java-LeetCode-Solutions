class Solution {
    public List<Integer> findDuplicates(int[] nums) {
     ArrayList<Integer> list = new ArrayList<>();
     HashSet<Integer> set = new HashSet<>();
     int ans = 0;
     for(int i : nums)
     {
        if(set.contains(i))
        {
            list.add(i);
        }
        else
        {
            set.add(i);
        }
        
     }
     return list;   
    }
}