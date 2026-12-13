class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> ds=new ArrayList<>();
        f(ans,ds,0,nums,nums.length);
        return ans;
    }
    public void f(List<List<Integer>> ans,List<Integer> ds,int i,int nums[],int n)
    {
        if(i==n)
        {
            ans.add(new ArrayList<>(ds));
            return;
        }
        ds.add(nums[i]);
        f(ans,ds,i+1,nums,n);
        ds.remove(ds.size()-1);
        f(ans,ds,i+1,nums,n);
    }
            
}
