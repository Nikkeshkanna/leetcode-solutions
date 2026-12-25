class Solution {
    public List<Integer> findMissingElements(int[] nums) 
    {
        ArrayList<Integer> con=new ArrayList<>();
        Arrays.sort(nums);
        int count=0;
        for(int i=nums[0];i<=nums[nums.length-1];i++)
        {
            if(i==nums[count])
            {
                count++;
            }else{
                con.add(i);
            }
        }
        return con;
        
    }
}