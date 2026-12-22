class Solution {
    public void sortColors(int[] nums) {
      int zero=-1;
      int one=-1;
      int two=-1;
      for(int i : nums)
      {
        if(i==0)
        {
            nums[++two]=2;
            nums[++one]=1;
            nums[++zero]=0;
        }
        else if(i==1)
        {
             nums[++two]=2;
            nums[++one]=1;
        }
        else
        {
            nums[++two]=2;
        }
      } 
    }
}