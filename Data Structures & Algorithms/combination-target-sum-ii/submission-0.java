class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        int nums[]=candidates;
        Arrays.sort(candidates);
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> ds=new ArrayList<>();
        f(ans,ds,0,target,nums.length,nums);
        return ans;
    }
    public void f(List<List<Integer>> ans,List<Integer> ds ,int i,int target,int n,int nums[])
    {
        if(target==0)
        {
            ans.add(new ArrayList<>(ds));
            return;
        }
        if(target<0 || i>n-1)
        {
            return;
        }
        ds.add(nums[i]);
        f(ans,ds,i+1,target-nums[i],n,nums);
        ds.remove(ds.size()-1);
        while(i+1<n && nums[i]==nums[i+1])
        {
            i++;
        }
        f(ans,ds,i+1,target,n,nums);
    }
}
