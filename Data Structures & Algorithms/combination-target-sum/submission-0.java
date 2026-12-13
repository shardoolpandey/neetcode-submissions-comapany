class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> ds=new ArrayList<>();
        f(ans,ds,target,0,nums.length,nums);
        return ans;
    }
    public void f(List<List<Integer>> ans,List<Integer> ds,int target,int i,int n,int nums[])
    {
        if(target==0)
        {
            ans.add(new ArrayList<>(ds));
            return;
        }
        if(target<0 || i>nums.length-1)
        {
             return;
        }
        ds.add(nums[i]);
        f(ans,ds,target-nums[i],i,n,nums);
        ds.remove(ds.size()-1);
        f(ans,ds,target,i+1,n,nums);
    }
}
